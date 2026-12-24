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
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pj1 extends e implements tw7, uu5 {
    public TLRPC.FileLocation E;
    public String F;
    public LinearLayout G;
    public jm5 H;
    public EditTextBoldCursor I;
    public boolean J;
    public cd9 K;
    public u1 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public oc6 Q;
    public id9 R;
    public id9 S;
    public wxb T;
    public wxb U;
    public dg1 V;
    public jm5 W;
    public int X;
    public String Y;
    public f41 Z;
    public gxa a;
    public boolean a0;
    public h9a b;
    public boolean b0;
    public nj1 c;
    public boolean c0;
    public aoa d;
    public TLRPC.TL_chatInviteExported d0;
    public vc0 e;
    public boolean e0;
    public k91 f;
    public wxb f0;
    public final ArrayList g0;
    public lj1 h;
    public bi6 h0;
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
    public mj1 r;
    public boolean r0;
    public final ad0 s;
    public boolean s0;
    public Integer t0;
    public vpc u0;
    public de v0;
    public final vu5 w;
    public final gj1 w0;
    public EditTextBoldCursor x;
    public int x0;
    public TLRPC.FileLocation y;

    public pj1(Bundle bundle) {
        super(bundle);
        this.g0 = new ArrayList();
        byte b = 1;
        this.k0 = true;
        byte b2 = 0;
        this.w0 = new gj1(this, b2);
        int i = bundle.getInt("step", 0);
        this.i0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.l0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new ad0((k0c) null);
            this.w = new vu5(1, true, true);
            TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
            tLMethod_channels_checkUsername.username = "1";
            tLMethod_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new hj1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.k0 = z;
            this.b0 = !z;
            if (!z && !this.e0) {
                this.e0 = true;
                m0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new hj1(this, b2));
            }
        }
        this.j0 = bundle.getLong("chat_id", 0L);
    }

    @Override // uu5
    public final void I(float f) {
        mj1 mj1Var = this.r;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(f);
    }

    @Override // uu5
    public final void O(boolean z, boolean z2) {
        mj1 mj1Var = this.r;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(0.0f);
    }

    @Override // uu5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.b7));
        hashSet.add(Integer.valueOf(p0c.a7));
        hashSet.add(Integer.valueOf(p0c.F6));
    }

    public final void b0() {
        int v0 = p0c.v0(null, p0c.O7, false) + ((p0c.v0(null, p0c.N7, false) + ((p0c.v0(null, p0c.M7, false) + ((p0c.v0(null, p0c.L7, false) + ((p0c.v0(null, p0c.K7, false) + ((p0c.v0(null, p0c.J7, false) + ((p0c.v0(null, p0c.I7, false) + (p0c.v0(null, p0c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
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

    public final void c0(String str) {
        if (str == null || str.length() <= 0) {
            this.V.setVisibility(8);
        } else {
            this.V.setVisibility(0);
        }
        f41 f41Var = this.Z;
        if (f41Var != null) {
            bm.r(f41Var);
            this.Z = null;
            this.Y = null;
            if (this.X != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
            }
        }
        this.a0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.V.setText(wi6.M0(2131748578, null));
                dg1 dg1Var = this.V;
                int i = p0c.j7;
                dg1Var.setTag(Integer.valueOf(i));
                r1c.X(this.V, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.V.setText(wi6.M0(2131748574, null));
                    dg1 dg1Var2 = this.V;
                    int i3 = p0c.j7;
                    dg1Var2.setTag(Integer.valueOf(i3));
                    r1c.X(this.V, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.V.setText(wi6.M0(2131748578, null));
                    dg1 dg1Var3 = this.V;
                    int i4 = p0c.j7;
                    dg1Var3.setTag(Integer.valueOf(i4));
                    r1c.X(this.V, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.V.setText(wi6.M0(2131748576, null));
            dg1 dg1Var4 = this.V;
            int i5 = p0c.j7;
            dg1Var4.setTag(Integer.valueOf(i5));
            r1c.X(this.V, i5, null);
            return;
        }
        int length = str.length();
        dg1 dg1Var5 = this.V;
        if (length > 32) {
            dg1Var5.setText(wi6.M0(2131748577, null));
            dg1 dg1Var6 = this.V;
            int i6 = p0c.j7;
            dg1Var6.setTag(Integer.valueOf(i6));
            r1c.X(this.V, i6, null);
            return;
        }
        dg1Var5.setText(wi6.M0(2131748591, null));
        dg1 dg1Var7 = this.V;
        int i7 = p0c.z6;
        dg1Var7.setTag(Integer.valueOf(i7));
        r1c.X(this.V, i7, null);
        this.Y = str;
        f41 f41Var2 = new f41(this, str, (byte) 28);
        this.Z = f41Var2;
        bm.h3(f41Var2, 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        nj1 nj1Var;
        final pj1 pj1Var = this;
        nj1 nj1Var2 = pj1Var.c;
        if (nj1Var2 != null) {
            nj1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        pj1Var.setHasOwnBackground(true);
        pj1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        pj1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(pj1Var, (byte) 23));
        dxa dxaVar = pj1Var.simpleActionBar;
        int i = pj1Var.i0;
        pj1Var.a = dxaVar.C(1, wi6.M0(i == 0 ? 2131751709 : pj1Var.u0 == null ? 2131747847 : 2131751310, null), null, null);
        u1 u1Var = new u1(context, (byte) 9);
        pj1Var.L = u1Var;
        u1Var.setOrientation(1);
        final byte b = 0;
        h9a h9aVar = new h9a(context, pj1Var.L, pj1Var.resourceProvider, false);
        pj1Var.b = h9aVar;
        h9aVar.setFillViewport(true);
        pj1Var.b.setDrawBackground(true);
        pj1Var.b.setOverScrollMode(0);
        pj1Var.b.addView(pj1Var.L, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            pj1Var.simpleActionBar.setTitle(wi6.M0(2131747948, null));
            nz0 nz0Var = new nz0(pj1Var, context, c6 == true ? 1 : 0);
            nz0Var.setOnTouchListener(new s8((byte) 24));
            nz0Var.addView(pj1Var.b, o6f.g());
            pj1Var.fragmentView = nz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            pj1Var.L.addView(frameLayout, o6f.o(-1, -2));
            vc0 vc0Var = new vc0(b2, context, pj1Var);
            pj1Var.e = vc0Var;
            vc0Var.setRoundRadius(bm.M(32.0f));
            ad0 ad0Var = pj1Var.s;
            ad0Var.j(5L, null, null, null);
            pj1Var.e.setImageDrawable(ad0Var);
            vc0 vc0Var2 = pj1Var.e;
            boolean z = wi6.a0;
            frameLayout.addView(vc0Var2, o6f.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91((Object) pj1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            pj1Var.f = k91Var;
            k91Var.setContentDescription(wi6.M0(2131752168, null));
            k91 k91Var2 = pj1Var.f;
            boolean z2 = wi6.a0;
            frameLayout.addView(k91Var2, o6f.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            pj1Var.f.setOnClickListener(new ij1(pj1Var, c4 == true ? 1 : 0));
            pj1Var.K = new cd9(R.raw.camera, bm.M(60.0f), bm.M(60.0f), false, null);
            lj1 lj1Var = new lj1(b, context, pj1Var);
            pj1Var.h = lj1Var;
            lj1Var.setScaleType(ImageView.ScaleType.CENTER);
            pj1Var.h.setAnimation(pj1Var.K);
            pj1Var.h.setEnabled(false);
            pj1Var.h.setClickable(false);
            pj1Var.h.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
            lj1 lj1Var2 = pj1Var.h;
            boolean z3 = wi6.a0;
            frameLayout.addView(lj1Var2, o6f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            mj1 mj1Var = new mj1(pj1Var, context, b);
            pj1Var.r = mj1Var;
            mj1Var.setSize(bm.M(30.0f));
            pj1Var.r.setProgressColor(-1);
            pj1Var.r.setNoProgress(false);
            mj1 mj1Var2 = pj1Var.r;
            boolean z4 = wi6.a0;
            frameLayout.addView(mj1Var2, o6f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            pj1Var.i0(false, false);
            nj1 nj1Var3 = new nj1(context, nz0Var, pj1Var, 0, false, null, (byte) 0);
            pj1Var = pj1Var;
            pj1Var.c = nj1Var3;
            nj1Var3.K = true;
            nj1Var3.setHint(wi6.M0(2131751080, null));
            String str = pj1Var.F;
            if (str != null) {
                pj1Var.c.setText(str);
                pj1Var.F = null;
            }
            pj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            pj1Var.c.getEditText().setSingleLine(true);
            pj1Var.c.getEditText().setImeOptions(5);
            pj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(pj1Var) { // from class: jj1
                public final /* synthetic */ pj1 b;

                {
                    this.b = pj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    pj1 pj1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(pj1Var2.c.getEditText().getText())) {
                                pj1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                pj1Var2.h0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            pj1Var.c.getEditText().addTextChangedListener(new oj1(pj1Var, b));
            nj1 nj1Var4 = pj1Var.c;
            boolean z5 = wi6.a0;
            frameLayout.addView(nj1Var4, o6f.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            pj1Var.L.addView(new aoa(context, (nu9) null), o6f.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            pj1Var.L.addView(frameLayout2, o6f.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            pj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            r1c.D(pj1Var.x, p0c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = pj1Var.x;
            int i2 = p0c.A6;
            r1c.X(editTextBoldCursor2, i2, null);
            pj1Var.x.setBackgroundDrawable(null);
            pj1Var.x.setPadding(0, 0, 0, bm.M(6.0f));
            pj1Var.x.setGravity(wi6.a0 ? 5 : 3);
            pj1Var.x.setInputType(180225);
            pj1Var.x.setImeOptions(6);
            pj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(xw7.E1)});
            pj1Var.x.setHint(wi6.M0(2131751415, null));
            r1c.v(pj1Var.x, i2, null);
            pj1Var.x.setCursorSize(bm.M(20.0f));
            pj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(pj1Var.x, o6f.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = pj1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(pj1Var) { // from class: jj1
                public final /* synthetic */ pj1 b;

                {
                    this.b = pj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    pj1 pj1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(pj1Var2.c.getEditText().getText())) {
                                pj1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                pj1Var2.h0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            wxb wxbVar = new wxb(context, pj1Var.resourceProvider);
            pj1Var.U = wxbVar;
            wxbVar.setText(wi6.M0(2131751418, null));
            pj1Var.L.addView(pj1Var.U, o6f.o(-1, -2));
            gxa gxaVar = pj1Var.a;
            if (gxaVar != null && i == 0 && (nj1Var = pj1Var.c) != null) {
                gxaVar.a(nj1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(pj1Var.b, o6f.g());
            pj1Var.fragmentView = frameLayout3;
            pk7 messagesController = pj1Var.getMessagesController();
            long j = pj1Var.j0;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            boolean z6 = M0 != null && (!bf2.T(M0) || bf2.n0(M0));
            pj1Var.J = z6;
            pj1Var.simpleActionBar.setTitle(wi6.M0(z6 ? 2131749072 : 2131752254, null));
            jm5 jm5Var = new jm5(context, 23);
            pj1Var.H = jm5Var;
            jm5Var.setHeight(46);
            pj1Var.H.setText(wi6.M0(pj1Var.J ? 2131749063 : 2131752232, null));
            pj1Var.L.addView(pj1Var.H);
            LinearLayout linearLayout = new LinearLayout(context);
            pj1Var.G = linearLayout;
            linearLayout.setOrientation(1);
            pj1Var.L.addView(pj1Var.G, o6f.o(-1, -2));
            pj1Var.R = new id9(context, false);
            Boolean bool = pj1Var.l0;
            if (bool != null && !bool.booleanValue()) {
                pj1Var.b0 = true;
            }
            boolean z7 = pj1Var.J;
            id9 id9Var = pj1Var.R;
            if (z7) {
                id9Var.b(wi6.M0(2131748307, null), wi6.M0(2131748306, null), false, !pj1Var.b0);
            } else {
                id9Var.b(wi6.M0(2131752279, null), wi6.M0(2131752276, null), false, !pj1Var.b0);
            }
            pj1Var.R.setOnClickListener(new ij1(pj1Var, b2));
            if (bool == null || bool.booleanValue()) {
                pj1Var.G.addView(pj1Var.R, o6f.o(-1, -2));
            }
            pj1Var.S = new id9(context, false);
            if (bool != null && bool.booleanValue()) {
                pj1Var.b0 = false;
            }
            boolean z8 = pj1Var.J;
            id9 id9Var2 = pj1Var.S;
            if (z8) {
                id9Var2.b(wi6.M0(2131748310, null), wi6.M0(2131748309, null), false, pj1Var.b0);
            } else {
                id9Var2.b(wi6.M0(2131752290, null), wi6.M0(2131752289, null), false, pj1Var.b0);
            }
            pj1Var.S.setOnClickListener(new ij1(pj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                pj1Var.G.addView(pj1Var.S, o6f.o(-1, -2));
            }
            aoa aoaVar = new aoa(context, (nu9) null);
            pj1Var.d = aoaVar;
            pj1Var.L.addView(aoaVar, o6f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            pj1Var.N = linearLayout2;
            linearLayout2.setOrientation(1);
            pj1Var.L.addView(pj1Var.N, o6f.o(-1, -2));
            jm5 jm5Var2 = new jm5(context, 23);
            pj1Var.W = jm5Var2;
            pj1Var.N.addView(jm5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            pj1Var.O = linearLayout3;
            linearLayout3.setOrientation(0);
            pj1Var.N.addView(pj1Var.O, o6f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            pj1Var.I = editTextBoldCursor4;
            editTextBoldCursor4.setText(pk7.u1(pj1Var.currentAccount).P2 + "/");
            pj1Var.I.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = pj1Var.I;
            int i3 = p0c.B6;
            r1c.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = pj1Var.I;
            int i4 = p0c.A6;
            r1c.X(editTextBoldCursor6, i4, null);
            pj1Var.I.setMaxLines(1);
            pj1Var.I.setLines(1);
            pj1Var.I.setEnabled(false);
            pj1Var.I.setBackgroundDrawable(null);
            pj1Var.I.setPadding(0, 0, 0, 0);
            pj1Var.I.setSingleLine(true);
            pj1Var.I.setInputType(163840);
            pj1Var.I.setImeOptions(6);
            pj1Var.O.addView(pj1Var.I, o6f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            pj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            r1c.D(pj1Var.x, i3, null);
            r1c.X(pj1Var.x, i4, null);
            pj1Var.x.setMaxLines(1);
            pj1Var.x.setLines(1);
            pj1Var.x.setBackgroundDrawable(null);
            pj1Var.x.setPadding(0, 0, 0, 0);
            pj1Var.x.setSingleLine(true);
            pj1Var.x.setInputType(163872);
            pj1Var.x.setImeOptions(6);
            pj1Var.x.setHint(wi6.M0(2131752222, null));
            r1c.v(pj1Var.x, i4, null);
            pj1Var.x.setCursorSize(bm.M(20.0f));
            pj1Var.x.setCursorWidth(1.5f);
            pj1Var.O.addView(pj1Var.x, o6f.o(-1, 36));
            pj1Var.x.addTextChangedListener(new oj1(pj1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            pj1Var.P = linearLayout4;
            linearLayout4.setOrientation(1);
            pj1Var.N.addView(pj1Var.P, o6f.o(-1, -2));
            oc6 oc6Var = new oc6(context, pj1Var, null, true, bf2.T(pj1Var.getMessagesController().M0(Long.valueOf(j))));
            pj1Var.Q = oc6Var;
            oc6Var.b(true);
            pj1Var.Q.e(0, null, false);
            pj1Var.P.addView(pj1Var.Q);
            dg1 dg1Var = new dg1((byte) (c == true ? 1 : 0), context, (Object) pj1Var);
            pj1Var.V = dg1Var;
            r1c.G(dg1Var, p0c.D6, null);
            r1c.C(pj1Var.V, p0c.E6, null);
            pj1Var.V.setTextSize(1, 15.0f);
            pj1Var.V.setGravity(wi6.a0 ? 5 : 3);
            pj1Var.V.setVisibility(8);
            pj1Var.V.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
            pj1Var.N.addView(pj1Var.V, o6f.t(-2, -2, wi6.a0 ? 5 : 3, 20, 3, 20, 7));
            wxb wxbVar2 = new wxb(context, pj1Var.resourceProvider);
            pj1Var.T = wxbVar2;
            pj1Var.L.addView(wxbVar2, o6f.o(-1, -2));
            bi6 bi6Var = new bi6(context);
            pj1Var.h0 = bi6Var;
            pj1Var.L.addView(bi6Var, o6f.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            pj1Var.M = linearLayout5;
            linearLayout5.setOrientation(1);
            pj1Var.L.addView(pj1Var.M, o6f.o(-1, -2));
            wxb wxbVar3 = new wxb(context, pj1Var.resourceProvider);
            pj1Var.f0 = wxbVar3;
            pj1Var.L.addView(wxbVar3, o6f.o(-1, -2));
            pj1Var.m0();
        }
        return pj1Var.fragmentView;
    }

    @Override // uu5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0(String str) {
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
        tLMethod_channels_checkUsername.username = str;
        tLMethod_channels_checkUsername.channel = pk7.u1(this.currentAccount).h1(this.j0);
        this.X = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new mo0((Object) this, (Object) str, (Object) tLMethod_channels_checkUsername, (byte) 14), 2);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.U) {
            de deVar = this.v0;
            if (deVar != null) {
                try {
                    deVar.dismiss();
                    this.v0 = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            l0(false);
            this.s0 = false;
            return;
        }
        if (i == xw7.T) {
            de deVar2 = this.v0;
            if (deVar2 != null) {
                try {
                    deVar2.dismiss();
                    this.v0 = null;
                } catch (Exception e2) {
                    zf4.g(e2, true);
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
                pk7.u1(this.currentAccount).z(longValue, null, this.m0, this.n0, this.o0, this.q0, this.p0, this.y, this.E, null);
            }
            pj1 pj1Var = new pj1(bundle);
            pj1Var.u0 = this.u0;
            presentFragment(pj1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        vu5 vu5Var = this.w;
        if (vu5Var == null || !vu5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        vu5 vu5Var = this.w;
        return (vu5Var == null || dialog != vu5Var.c) && super.dismissDialogOnPause(dialog);
    }

    public final /* synthetic */ void e0(TLRPC.Chat chat) {
        TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
        tLMethod_channels_updateUsername.channel = pk7.i1(chat);
        tLMethod_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_updateUsername, new hj1(this, (byte) 2), 64);
    }

    public final void f0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            deVar.U = bm.W2(wi6.a0("RevokeLinkAlert", null, 2131745611, pk7.u1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        } else {
            deVar.U = bm.W2(wi6.a0("RevokeLinkAlertChannel", null, 2131745610, pk7.u1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(wi6.M0(2131745613, null), new n11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(deVar);
    }

    public final /* synthetic */ void g0(de deVar) {
        this.s0 = false;
        this.r0 = false;
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        l0(false);
        deVar.dismiss();
    }

    @Override // uu5
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override // uu5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h9a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        nj1 nj1Var = this.c;
        int i = p0c.e6;
        arrayList.add(new t1c(nj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        nj1 nj1Var2 = this.c;
        int i2 = p0c.f6;
        arrayList.add(new t1c(nj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        LinearLayout linearLayout = this.P;
        int i3 = p0c.c6;
        arrayList.add(new t1c(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.h0, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(this.R, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        return arrayList;
    }

    public final void h0() {
        gj1 gj1Var = this.w0;
        int i = this.i0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.s0) {
                    j0();
                    return;
                }
                if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    bm.D3(this.c);
                    return;
                }
                this.s0 = true;
                bm.h3(gj1Var, 200L);
                if (this.w.g()) {
                    this.r0 = true;
                    return;
                } else {
                    this.t0 = Integer.valueOf(pk7.u1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.b0;
            long j = this.j0;
            if (z) {
                vpc vpcVar = this.u0;
                if (vpcVar != null) {
                    vpcVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = wi6.M0(2131752277, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131752278, null);
                    alertDialog$Builder.j(wi6.M0(2131751997, null), null);
                    showDialog(deVar);
                    return;
                }
                if (!this.a0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    bm.D3(this.V);
                    return;
                }
                bm.h3(gj1Var, 200L);
                pk7 u1 = pk7.u1(this.currentAccount);
                String str = this.Y;
                gj1 gj1Var2 = new gj1(this, (byte) 3);
                gj1 gj1Var3 = new gj1(this, (byte) 4);
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                long j2 = this.j0;
                tLMethod_channels_updateUsername.channel = u1.h1(j2);
                tLMethod_channels_updateUsername.username = str;
                u1.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new nh7(u1, j2, str, gj1Var2, this, tLMethod_channels_updateUsername, gj1Var3), 64);
            }
            if (this.u0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new pj5(bundle), true);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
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
            lj1 lj1Var = this.h;
            if (z) {
                lj1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            lj1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            lj1 lj1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(lj1Var2, (Property<lj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<mj1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            lj1 lj1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(lj1Var3, (Property<lj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<mj1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new a8((byte) 12, (Object) this, z));
        this.n.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.v0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131744313, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131744314, null);
        alertDialog$Builder.j(wi6.M0(2131742686, null), null);
        alertDialog$Builder.g(wi6.M0(2131744322, null), new bf1((Object) this, (byte) 2));
        this.v0 = alertDialog$Builder.o();
    }

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        qb6 qb6Var = new qb6(2, this.currentAccount, null, getParentActivity(), this);
        qb6Var.m2 = true;
        qb6Var.y2 = new gj1(this, (byte) 2);
        showDialog(qb6Var);
    }

    public final void l0(boolean z) {
        if (!z) {
            bm.r(this.w0);
        }
        gxa gxaVar = this.a;
        if (gxaVar != null) {
            gxaVar.b(z);
        }
    }

    public final void m0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.b0 || this.k0) {
            wxb wxbVar = this.T;
            int i2 = p0c.v6;
            wxbVar.setTag(Integer.valueOf(i2));
            r1c.X(this.T.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.f0.setVisibility(8);
            this.M.setVisibility(8);
            this.N.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z = this.J;
            wxb wxbVar2 = this.T;
            boolean z2 = this.b0;
            if (z) {
                wxbVar2.setText(wi6.M0(z2 ? 2131748308 : 2131748305, null));
                this.W.setText(this.b0 ? wi6.M0(2131752366, null) : wi6.M0(2131752348, null));
            } else {
                wxbVar2.setText(wi6.M0(z2 ? 2131752288 : 2131752223, null));
                this.W.setText(this.b0 ? wi6.M0(2131752366, null) : wi6.M0(2131752348, null));
            }
            this.O.setVisibility(this.b0 ? 8 : 0);
            this.P.setVisibility(this.b0 ? 0 : 8);
            this.N.setPadding(0, 0, 0, this.b0 ? 0 : bm.M(7.0f));
            oc6 oc6Var = this.Q;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.d0;
            oc6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            dg1 dg1Var = this.V;
            if (!this.b0 && dg1Var.length() != 0) {
                i = 0;
            }
            dg1Var.setVisibility(i);
        } else {
            this.T.setText(wi6.M0(2131752508, null));
            wxb wxbVar3 = this.T;
            int i3 = p0c.j7;
            wxbVar3.setTag(Integer.valueOf(i3));
            r1c.X(this.T.getTextView(), i3, null);
            this.N.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.e0;
            bi6 bi6Var = this.h0;
            if (z3) {
                bi6Var.setVisibility(0);
                this.M.setVisibility(8);
                this.f0.setVisibility(8);
            } else {
                bi6Var.setVisibility(8);
                this.M.setVisibility(0);
                this.f0.setVisibility(0);
            }
        }
        this.R.a(!this.b0);
        this.S.a(this.b0);
        this.x.clearFocus();
        bm.x1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nj1 nj1Var = this.c;
        if (nj1Var == null || !nj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.T);
        xw7.f(this.currentAccount).b(this, xw7.U);
        if (this.i0 == 1 && !this.c0 && this.d0 == null) {
            pk7 messagesController = getMessagesController();
            long j = this.j0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.d0 = N0.exported_invite;
            }
            if (this.d0 == null) {
                this.c0 = true;
                TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
                tLMethod_messages_getExportedChatInvites.peer = getMessagesController().l1(-j);
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().s1(getUserConfig().f());
                tLMethod_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getExportedChatInvites, new hj1(this, (byte) 3));
            }
        }
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.a = this;
            vu5Var.b = this;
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
        xw7.f(this.currentAccount).n(this, xw7.T);
        xw7.f(this.currentAccount).n(this, xw7.U);
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.c();
        }
        bm.C2(getParentActivity(), this.classGuid);
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.u();
        }
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.v();
        }
        bm.Z2(getParentActivity(), this.classGuid);
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            b0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            bi6 bi6Var = this.h0;
            if (bi6Var == null || bi6Var.getChildCount() <= 0 || !(this.h0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(p0c.v0(null, p0c.b6, false));
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.i0 == 1) {
            return;
        }
        this.c.requestFocus();
        nj1 nj1Var = this.c;
        hx3 hx3Var = nj1Var.a;
        hx3Var.requestFocus();
        mx3 mx3Var = nj1Var.Q;
        if (mx3Var != null) {
            ((u22) ((mnd) mx3Var).b).v(hx3Var);
        } else {
            bm.I3(hx3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.i0 == 0) {
            vu5 vu5Var = this.w;
            if (vu5Var != null) {
                vu5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                nj1 nj1Var = this.c;
                if (nj1Var != null) {
                    nj1Var.setText(string);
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
            vu5 vu5Var = this.w;
            if (vu5Var != null && (str = vu5Var.f) != null) {
                bundle.putString("path", str);
            }
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                String obj = nj1Var.getText().toString();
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

    @Override // uu5
    public final boolean x() {
        return false;
    }

    @Override // uu5
    public final void T() {
    }
}
