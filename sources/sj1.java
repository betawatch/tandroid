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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sj1 extends e implements nv7, hu5 {
    public TLRPC.FileLocation E;
    public String F;
    public LinearLayout G;
    public vl5 H;
    public EditTextBoldCursor I;
    public boolean J;
    public db9 K;
    public u1 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public zb6 Q;
    public jb9 R;
    public jb9 S;
    public mvb T;
    public mvb U;
    public gg1 V;
    public vl5 W;
    public int X;
    public String Y;
    public i41 Z;
    public eva a;
    public boolean a0;
    public j7a b;
    public boolean b0;
    public qj1 c;
    public boolean c0;
    public zla d;
    public TLRPC.TL_chatInviteExported d0;
    public vc0 e;
    public boolean e0;
    public n91 f;
    public mvb f0;
    public final ArrayList g0;
    public oj1 h;
    public mh6 h0;
    public final int i0;
    public final long j0;
    public boolean k0;
    public final Boolean l0;
    public TLRPC.InputFile m0;
    public AnimatorSet n;
    public TLRPC.InputFile n0;
    public TLRPC.VideoSize o0;
    public String p0;
    public double q0;
    public pj1 r;
    public boolean r0;
    public final ad0 s;
    public boolean s0;
    public Integer t0;
    public qmc u0;
    public de v0;
    public final iu5 w;
    public final jj1 w0;
    public EditTextBoldCursor x;
    public int x0;
    public TLRPC.FileLocation y;

    public sj1(Bundle bundle) {
        super(bundle);
        this.g0 = new ArrayList();
        byte b = 1;
        this.k0 = true;
        byte b2 = 0;
        this.w0 = new jj1(this, b2);
        int i = bundle.getInt("step", 0);
        this.i0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.l0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new ad0((yxb) null);
            this.w = new iu5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new kj1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.k0 = z;
            this.b0 = !z;
            if (!z && !this.e0) {
                this.e0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new kj1(this, b2));
            }
        }
        this.j0 = bundle.getLong("chat_id", 0L);
    }

    @Override // hu5
    public final void J(float f) {
        pj1 pj1Var = this.r;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(f);
    }

    @Override // hu5
    public final void P(boolean z, boolean z2) {
        pj1 pj1Var = this.r;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(0.0f);
    }

    @Override // hu5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.b7));
        hashSet.add(Integer.valueOf(cyb.a7));
        hashSet.add(Integer.valueOf(cyb.F6));
    }

    public final void c0() {
        int v0 = cyb.v0(null, cyb.O7, false) + ((cyb.v0(null, cyb.N7, false) + ((cyb.v0(null, cyb.M7, false) + ((cyb.v0(null, cyb.L7, false) + ((cyb.v0(null, cyb.K7, false) + ((cyb.v0(null, cyb.J7, false) + ((cyb.v0(null, cyb.I7, false) + (cyb.v0(null, cyb.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v0 != this.x0) {
            this.x0 = v0;
            LinearLayout linearLayout = this.M;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.M.getChildAt(i);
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
    public final View createView(Context context) {
        qj1 qj1Var;
        final sj1 sj1Var = this;
        qj1 qj1Var2 = sj1Var.c;
        if (qj1Var2 != null) {
            qj1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        sj1Var.setHasOwnBackground(true);
        sj1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        sj1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(sj1Var, (byte) 23));
        bva bvaVar = sj1Var.simpleActionBar;
        int i = sj1Var.i0;
        sj1Var.a = bvaVar.C(1, hi6.M0(i == 0 ? 2131751712 : sj1Var.u0 == null ? 2131747896 : 2131751313, null), null, null);
        u1 u1Var = new u1(context, (byte) 9);
        sj1Var.L = u1Var;
        u1Var.setOrientation(1);
        final byte b = 0;
        j7a j7aVar = new j7a(context, sj1Var.L, sj1Var.resourceProvider, false);
        sj1Var.b = j7aVar;
        j7aVar.setFillViewport(true);
        sj1Var.b.setDrawBackground(true);
        sj1Var.b.setOverScrollMode(0);
        sj1Var.b.addView(sj1Var.L, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            sj1Var.simpleActionBar.setTitle(hi6.M0(2131747997, null));
            rz0 rz0Var = new rz0(sj1Var, context, c6 == true ? 1 : 0);
            rz0Var.setOnTouchListener(new s8((byte) 24));
            rz0Var.addView(sj1Var.b, h3f.g());
            sj1Var.fragmentView = rz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            sj1Var.L.addView(frameLayout, h3f.o(-1, -2));
            vc0 vc0Var = new vc0(b2, context, sj1Var);
            sj1Var.e = vc0Var;
            vc0Var.setRoundRadius(bm.M(32.0f));
            ad0 ad0Var = sj1Var.s;
            ad0Var.j(5L, null, null, null);
            sj1Var.e.setImageDrawable(ad0Var);
            vc0 vc0Var2 = sj1Var.e;
            boolean z = hi6.a0;
            frameLayout.addView(vc0Var2, h3f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            n91 n91Var = new n91((Object) sj1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            sj1Var.f = n91Var;
            n91Var.setContentDescription(hi6.M0(2131752171, null));
            n91 n91Var2 = sj1Var.f;
            boolean z2 = hi6.a0;
            frameLayout.addView(n91Var2, h3f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            sj1Var.f.setOnClickListener(new lj1(sj1Var, c4 == true ? 1 : 0));
            sj1Var.K = new db9(R.raw.camera, bm.M(60.0f), bm.M(60.0f), false, null);
            oj1 oj1Var = new oj1(b, context, sj1Var);
            sj1Var.h = oj1Var;
            oj1Var.setScaleType(ImageView.ScaleType.CENTER);
            sj1Var.h.setAnimation(sj1Var.K);
            sj1Var.h.setEnabled(false);
            sj1Var.h.setClickable(false);
            sj1Var.h.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
            oj1 oj1Var2 = sj1Var.h;
            boolean z3 = hi6.a0;
            frameLayout.addView(oj1Var2, h3f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            pj1 pj1Var = new pj1(sj1Var, context, b);
            sj1Var.r = pj1Var;
            pj1Var.setSize(bm.M(30.0f));
            sj1Var.r.setProgressColor(-1);
            sj1Var.r.setNoProgress(false);
            pj1 pj1Var2 = sj1Var.r;
            boolean z4 = hi6.a0;
            frameLayout.addView(pj1Var2, h3f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            sj1Var.j0(false, false);
            qj1 qj1Var3 = new qj1(context, rz0Var, sj1Var, 0, false, null, (byte) 0);
            sj1Var = sj1Var;
            sj1Var.c = qj1Var3;
            qj1Var3.K = true;
            qj1Var3.setHint(hi6.M0(2131751083, null));
            String str = sj1Var.F;
            if (str != null) {
                sj1Var.c.setText(str);
                sj1Var.F = null;
            }
            sj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            sj1Var.c.getEditText().setSingleLine(true);
            sj1Var.c.getEditText().setImeOptions(5);
            sj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(sj1Var) { // from class: mj1
                public final /* synthetic */ sj1 b;

                {
                    this.b = sj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    sj1 sj1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(sj1Var2.c.getEditText().getText())) {
                                sj1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                sj1Var2.i0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            sj1Var.c.getEditText().addTextChangedListener(new rj1(sj1Var, b));
            qj1 qj1Var4 = sj1Var.c;
            boolean z5 = hi6.a0;
            frameLayout.addView(qj1Var4, h3f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            sj1Var.L.addView(new zla(context, (ps9) null), h3f.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            sj1Var.L.addView(frameLayout2, h3f.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            sj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            ezb.D(sj1Var.x, cyb.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = sj1Var.x;
            int i2 = cyb.A6;
            ezb.X(editTextBoldCursor2, i2, null);
            sj1Var.x.setBackgroundDrawable(null);
            sj1Var.x.setPadding(0, 0, 0, bm.M(6.0f));
            sj1Var.x.setGravity(hi6.a0 ? 5 : 3);
            sj1Var.x.setInputType(180225);
            sj1Var.x.setImeOptions(6);
            sj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(rv7.E1)});
            sj1Var.x.setHint(hi6.M0(2131751418, null));
            ezb.v(sj1Var.x, i2, null);
            sj1Var.x.setCursorSize(bm.M(20.0f));
            sj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(sj1Var.x, h3f.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = sj1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(sj1Var) { // from class: mj1
                public final /* synthetic */ sj1 b;

                {
                    this.b = sj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    sj1 sj1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(sj1Var2.c.getEditText().getText())) {
                                sj1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                sj1Var2.i0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            mvb mvbVar = new mvb(context, sj1Var.resourceProvider);
            sj1Var.U = mvbVar;
            mvbVar.setText(hi6.M0(2131751421, null));
            sj1Var.L.addView(sj1Var.U, h3f.o(-1, -2));
            eva evaVar = sj1Var.a;
            if (evaVar != null && i == 0 && (qj1Var = sj1Var.c) != null) {
                evaVar.a(qj1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(sj1Var.b, h3f.g());
            sj1Var.fragmentView = frameLayout3;
            lj7 messagesController = sj1Var.getMessagesController();
            long j = sj1Var.j0;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            boolean z6 = M0 != null && (!bf2.T(M0) || bf2.n0(M0));
            sj1Var.J = z6;
            sj1Var.simpleActionBar.setTitle(hi6.M0(z6 ? 2131749121 : 2131752257, null));
            vl5 vl5Var = new vl5(context, 23);
            sj1Var.H = vl5Var;
            vl5Var.setHeight(46);
            sj1Var.H.setText(hi6.M0(sj1Var.J ? 2131749112 : 2131752235, null));
            sj1Var.L.addView(sj1Var.H);
            LinearLayout linearLayout = new LinearLayout(context);
            sj1Var.G = linearLayout;
            linearLayout.setOrientation(1);
            sj1Var.L.addView(sj1Var.G, h3f.o(-1, -2));
            sj1Var.R = new jb9(context, false);
            Boolean bool = sj1Var.l0;
            if (bool != null && !bool.booleanValue()) {
                sj1Var.b0 = true;
            }
            boolean z7 = sj1Var.J;
            jb9 jb9Var = sj1Var.R;
            if (z7) {
                jb9Var.b(hi6.M0(2131748356, null), hi6.M0(2131748355, null), false, !sj1Var.b0);
            } else {
                jb9Var.b(hi6.M0(2131752282, null), hi6.M0(2131752279, null), false, !sj1Var.b0);
            }
            sj1Var.R.setOnClickListener(new lj1(sj1Var, b2));
            if (bool == null || bool.booleanValue()) {
                sj1Var.G.addView(sj1Var.R, h3f.o(-1, -2));
            }
            sj1Var.S = new jb9(context, false);
            if (bool != null && bool.booleanValue()) {
                sj1Var.b0 = false;
            }
            boolean z8 = sj1Var.J;
            jb9 jb9Var2 = sj1Var.S;
            if (z8) {
                jb9Var2.b(hi6.M0(2131748359, null), hi6.M0(2131748358, null), false, sj1Var.b0);
            } else {
                jb9Var2.b(hi6.M0(2131752293, null), hi6.M0(2131752292, null), false, sj1Var.b0);
            }
            sj1Var.S.setOnClickListener(new lj1(sj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                sj1Var.G.addView(sj1Var.S, h3f.o(-1, -2));
            }
            zla zlaVar = new zla(context, (ps9) null);
            sj1Var.d = zlaVar;
            sj1Var.L.addView(zlaVar, h3f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            sj1Var.N = linearLayout2;
            linearLayout2.setOrientation(1);
            sj1Var.L.addView(sj1Var.N, h3f.o(-1, -2));
            vl5 vl5Var2 = new vl5(context, 23);
            sj1Var.W = vl5Var2;
            sj1Var.N.addView(vl5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            sj1Var.O = linearLayout3;
            linearLayout3.setOrientation(0);
            sj1Var.N.addView(sj1Var.O, h3f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            sj1Var.I = editTextBoldCursor4;
            editTextBoldCursor4.setText(lj7.s1(sj1Var.currentAccount).P2 + "/");
            sj1Var.I.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = sj1Var.I;
            int i3 = cyb.B6;
            ezb.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = sj1Var.I;
            int i4 = cyb.A6;
            ezb.X(editTextBoldCursor6, i4, null);
            sj1Var.I.setMaxLines(1);
            sj1Var.I.setLines(1);
            sj1Var.I.setEnabled(false);
            sj1Var.I.setBackgroundDrawable(null);
            sj1Var.I.setPadding(0, 0, 0, 0);
            sj1Var.I.setSingleLine(true);
            sj1Var.I.setInputType(163840);
            sj1Var.I.setImeOptions(6);
            sj1Var.O.addView(sj1Var.I, h3f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            sj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            ezb.D(sj1Var.x, i3, null);
            ezb.X(sj1Var.x, i4, null);
            sj1Var.x.setMaxLines(1);
            sj1Var.x.setLines(1);
            sj1Var.x.setBackgroundDrawable(null);
            sj1Var.x.setPadding(0, 0, 0, 0);
            sj1Var.x.setSingleLine(true);
            sj1Var.x.setInputType(163872);
            sj1Var.x.setImeOptions(6);
            sj1Var.x.setHint(hi6.M0(2131752225, null));
            ezb.v(sj1Var.x, i4, null);
            sj1Var.x.setCursorSize(bm.M(20.0f));
            sj1Var.x.setCursorWidth(1.5f);
            sj1Var.O.addView(sj1Var.x, h3f.o(-1, 36));
            sj1Var.x.addTextChangedListener(new rj1(sj1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            sj1Var.P = linearLayout4;
            linearLayout4.setOrientation(1);
            sj1Var.N.addView(sj1Var.P, h3f.o(-1, -2));
            zb6 zb6Var = new zb6(context, sj1Var, null, true, bf2.T(sj1Var.getMessagesController().M0(Long.valueOf(j))));
            sj1Var.Q = zb6Var;
            zb6Var.b(true);
            sj1Var.Q.e(0, null, false);
            sj1Var.P.addView(sj1Var.Q);
            gg1 gg1Var = new gg1((byte) (c == true ? 1 : 0), context, (Object) sj1Var);
            sj1Var.V = gg1Var;
            ezb.G(gg1Var, cyb.D6, null);
            ezb.C(sj1Var.V, cyb.E6, null);
            sj1Var.V.setTextSize(1, 15.0f);
            sj1Var.V.setGravity(hi6.a0 ? 5 : 3);
            sj1Var.V.setVisibility(8);
            sj1Var.V.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
            sj1Var.N.addView(sj1Var.V, h3f.t(-2, -2, hi6.a0 ? 5 : 3, 20, 3, 20, 7));
            mvb mvbVar2 = new mvb(context, sj1Var.resourceProvider);
            sj1Var.T = mvbVar2;
            sj1Var.L.addView(mvbVar2, h3f.o(-1, -2));
            mh6 mh6Var = new mh6(context);
            sj1Var.h0 = mh6Var;
            sj1Var.L.addView(mh6Var, h3f.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            sj1Var.M = linearLayout5;
            linearLayout5.setOrientation(1);
            sj1Var.L.addView(sj1Var.M, h3f.o(-1, -2));
            mvb mvbVar3 = new mvb(context, sj1Var.resourceProvider);
            sj1Var.f0 = mvbVar3;
            sj1Var.L.addView(mvbVar3, h3f.o(-1, -2));
            sj1Var.n0();
        }
        return sj1Var.fragmentView;
    }

    public final void d0(String str) {
        if (str == null || str.length() <= 0) {
            this.V.setVisibility(8);
        } else {
            this.V.setVisibility(0);
        }
        i41 i41Var = this.Z;
        if (i41Var != null) {
            bm.r(i41Var);
            this.Z = null;
            this.Y = null;
            if (this.X != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
            }
        }
        this.a0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.V.setText(hi6.M0(2131748627, null));
                gg1 gg1Var = this.V;
                int i = cyb.j7;
                gg1Var.setTag(Integer.valueOf(i));
                ezb.X(this.V, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.V.setText(hi6.M0(2131748623, null));
                    gg1 gg1Var2 = this.V;
                    int i3 = cyb.j7;
                    gg1Var2.setTag(Integer.valueOf(i3));
                    ezb.X(this.V, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.V.setText(hi6.M0(2131748627, null));
                    gg1 gg1Var3 = this.V;
                    int i4 = cyb.j7;
                    gg1Var3.setTag(Integer.valueOf(i4));
                    ezb.X(this.V, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.V.setText(hi6.M0(2131748625, null));
            gg1 gg1Var4 = this.V;
            int i5 = cyb.j7;
            gg1Var4.setTag(Integer.valueOf(i5));
            ezb.X(this.V, i5, null);
            return;
        }
        int length = str.length();
        gg1 gg1Var5 = this.V;
        if (length > 32) {
            gg1Var5.setText(hi6.M0(2131748626, null));
            gg1 gg1Var6 = this.V;
            int i6 = cyb.j7;
            gg1Var6.setTag(Integer.valueOf(i6));
            ezb.X(this.V, i6, null);
            return;
        }
        gg1Var5.setText(hi6.M0(2131748640, null));
        gg1 gg1Var7 = this.V;
        int i7 = cyb.z6;
        gg1Var7.setTag(Integer.valueOf(i7));
        ezb.X(this.V, i7, null);
        this.Y = str;
        i41 i41Var2 = new i41(this, str, (byte) 28);
        this.Z = i41Var2;
        bm.g3(i41Var2, 300L);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.U) {
            de deVar = this.v0;
            if (deVar != null) {
                try {
                    deVar.dismiss();
                    this.v0 = null;
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
            m0(false);
            this.s0 = false;
            return;
        }
        if (i == rv7.T) {
            de deVar2 = this.v0;
            if (deVar2 != null) {
                try {
                    deVar2.dismiss();
                    this.v0 = null;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.k0);
            Boolean bool = this.l0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.m0 != null || this.n0 != null || this.o0 != null) {
                lj7.s1(this.currentAccount).z(longValue, null, this.m0, this.n0, this.o0, this.q0, this.p0, this.y, this.E, null);
            }
            sj1 sj1Var = new sj1(bundle);
            sj1Var.u0 = this.u0;
            presentFragment(sj1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        iu5 iu5Var = this.w;
        if (iu5Var == null || !iu5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        iu5 iu5Var = this.w;
        return (iu5Var == null || dialog != iu5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // hu5
    public final boolean e() {
        return true;
    }

    public final /* synthetic */ void e0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = lj7.s1(this.currentAccount).h1(this.j0);
        this.X = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new oo0((Object) this, (Object) str, (Object) tL_channels_checkUsername, (byte) 14), 2);
    }

    public final /* synthetic */ void f0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = lj7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new kj1(this, (byte) 2), 64);
    }

    public final void g0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = hi6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            deVar.U = bm.V2(hi6.a0("RevokeLinkAlert", null, 2131745661, lj7.s1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        } else {
            deVar.U = bm.V2(hi6.a0("RevokeLinkAlertChannel", null, 2131745660, lj7.s1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.j(hi6.M0(2131745663, null), new q11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(deVar);
    }

    @Override // hu5
    public final yl8 getCloseIntoObject() {
        return null;
    }

    @Override // hu5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final j7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        qj1 qj1Var = this.c;
        int i = cyb.e6;
        arrayList.add(new gzb(qj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        qj1 qj1Var2 = this.c;
        int i2 = cyb.f6;
        arrayList.add(new gzb(qj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        LinearLayout linearLayout = this.P;
        int i3 = cyb.c6;
        arrayList.add(new gzb(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.h0, 0, new Class[]{mh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (fzb) null, cyb.b6));
        arrayList.add(new gzb(this.R, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i3));
        return arrayList;
    }

    public final /* synthetic */ void h0(de deVar) {
        this.s0 = false;
        this.r0 = false;
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        m0(false);
        deVar.dismiss();
    }

    public final void i0() {
        jj1 jj1Var = this.w0;
        int i = this.i0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.s0) {
                    k0();
                    return;
                }
                if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    bm.C3(this.c);
                    return;
                }
                this.s0 = true;
                bm.g3(jj1Var, 200L);
                if (this.w.g()) {
                    this.r0 = true;
                    return;
                } else {
                    this.t0 = Integer.valueOf(lj7.s1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.b0;
            long j = this.j0;
            if (z) {
                qmc qmcVar = this.u0;
                if (qmcVar != null) {
                    qmcVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = hi6.M0(2131752280, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131752281, null);
                    alertDialog$Builder.j(hi6.M0(2131752000, null), null);
                    showDialog(deVar);
                    return;
                }
                if (!this.a0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    bm.C3(this.V);
                    return;
                }
                bm.g3(jj1Var, 200L);
                lj7 s1 = lj7.s1(this.currentAccount);
                String str = this.Y;
                jj1 jj1Var2 = new jj1(this, (byte) 3);
                jj1 jj1Var3 = new jj1(this, (byte) 4);
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                long j2 = this.j0;
                tL_channels_updateUsername.channel = s1.h1(j2);
                tL_channels_updateUsername.username = str;
                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new lg7(s1, j2, str, jj1Var2, this, tL_channels_updateUsername, jj1Var3), 64);
            }
            if (this.u0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new bj5(bundle), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z, boolean z2) {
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
            oj1 oj1Var = this.h;
            if (z) {
                oj1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            oj1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            oj1 oj1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var2, (Property<oj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<pj1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            oj1 oj1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(oj1Var3, (Property<oj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<pj1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new a8((byte) 13, (Object) this, z));
        this.n.start();
    }

    public final void k0() {
        if (this.v0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = hi6.M0(2131744392, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131744393, null);
        alertDialog$Builder.j(hi6.M0(2131742767, null), null);
        alertDialog$Builder.g(hi6.M0(2131744401, null), new ff1((Object) this, (byte) 2));
        this.v0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        bb6 bb6Var = new bb6(2, this.currentAccount, null, getParentActivity(), this);
        bb6Var.m2 = true;
        bb6Var.y2 = new jj1(this, (byte) 2);
        showDialog(bb6Var);
    }

    public final void m0(boolean z) {
        if (!z) {
            bm.r(this.w0);
        }
        eva evaVar = this.a;
        if (evaVar != null) {
            evaVar.b(z);
        }
    }

    public final void n0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.b0 || this.k0) {
            mvb mvbVar = this.T;
            int i2 = cyb.v6;
            mvbVar.setTag(Integer.valueOf(i2));
            ezb.X(this.T.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.f0.setVisibility(8);
            this.M.setVisibility(8);
            this.N.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z = this.J;
            mvb mvbVar2 = this.T;
            boolean z2 = this.b0;
            if (z) {
                mvbVar2.setText(hi6.M0(z2 ? 2131748357 : 2131748354, null));
                this.W.setText(this.b0 ? hi6.M0(2131752369, null) : hi6.M0(2131752351, null));
            } else {
                mvbVar2.setText(hi6.M0(z2 ? 2131752291 : 2131752226, null));
                this.W.setText(this.b0 ? hi6.M0(2131752369, null) : hi6.M0(2131752351, null));
            }
            this.O.setVisibility(this.b0 ? 8 : 0);
            this.P.setVisibility(this.b0 ? 0 : 8);
            this.N.setPadding(0, 0, 0, this.b0 ? 0 : bm.M(7.0f));
            zb6 zb6Var = this.Q;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.d0;
            zb6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            gg1 gg1Var = this.V;
            if (!this.b0 && gg1Var.length() != 0) {
                i = 0;
            }
            gg1Var.setVisibility(i);
        } else {
            this.T.setText(hi6.M0(2131752508, null));
            mvb mvbVar3 = this.T;
            int i3 = cyb.j7;
            mvbVar3.setTag(Integer.valueOf(i3));
            ezb.X(this.T.getTextView(), i3, null);
            this.N.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.e0;
            mh6 mh6Var = this.h0;
            if (z3) {
                mh6Var.setVisibility(0);
                this.M.setVisibility(8);
                this.f0.setVisibility(8);
            } else {
                mh6Var.setVisibility(8);
                this.M.setVisibility(0);
                this.f0.setVisibility(0);
            }
        }
        this.R.a(!this.b0);
        this.S.a(this.b0);
        this.x.clearFocus();
        bm.w1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        iu5 iu5Var = this.w;
        if (iu5Var != null) {
            iu5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        qj1 qj1Var = this.c;
        if (qj1Var == null || !qj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        qj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.T);
        rv7.f(this.currentAccount).b(this, rv7.U);
        if (this.i0 == 1 && !this.c0 && this.d0 == null) {
            lj7 messagesController = getMessagesController();
            long j = this.j0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.d0 = N0.exported_invite;
            }
            if (this.d0 == null) {
                this.c0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new kj1(this, (byte) 3));
            }
        }
        iu5 iu5Var = this.w;
        if (iu5Var != null) {
            iu5Var.a = this;
            iu5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        rv7.f(this.currentAccount).n(this, rv7.T);
        rv7.f(this.currentAccount).n(this, rv7.U);
        iu5 iu5Var = this.w;
        if (iu5Var != null) {
            iu5Var.c();
        }
        bm.B2(getParentActivity(), this.classGuid);
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.u();
        }
        iu5 iu5Var = this.w;
        if (iu5Var != null) {
            iu5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        iu5 iu5Var = this.w;
        if (iu5Var != null) {
            iu5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.v();
        }
        bm.Y2(getParentActivity(), this.classGuid);
        iu5 iu5Var = this.w;
        if (iu5Var != null) {
            iu5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
        try {
            mh6 mh6Var = this.h0;
            if (mh6Var == null || mh6Var.getChildCount() <= 0 || !(this.h0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(cyb.v0(null, cyb.b6, false));
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.i0 == 1) {
            return;
        }
        this.c.requestFocus();
        qj1 qj1Var = this.c;
        ex3 ex3Var = qj1Var.a;
        ex3Var.requestFocus();
        kx3 kx3Var = qj1Var.Q;
        if (kx3Var != null) {
            ((b32) ((akd) kx3Var).a).w(ex3Var);
        } else {
            bm.H3(ex3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.i0 == 0) {
            iu5 iu5Var = this.w;
            if (iu5Var != null) {
                iu5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                qj1 qj1Var = this.c;
                if (qj1Var != null) {
                    qj1Var.setText(string);
                } else {
                    this.F = string;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.i0 == 0) {
            iu5 iu5Var = this.w;
            if (iu5Var != null && (str = iu5Var.f) != null) {
                bundle.putString("path", str);
            }
            qj1 qj1Var = this.c;
            if (qj1Var != null) {
                String obj = qj1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // hu5
    public final boolean y() {
        return false;
    }

    @Override // hu5
    public final void U() {
    }
}
