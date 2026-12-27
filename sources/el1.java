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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class el1 extends e implements m28, b06 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public mr5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public qi9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public hi6 T;
    public wi9 U;
    public wi9 V;
    public ond W;
    public ond X;
    public rh1 Y;
    public mr5 Z;
    public r3b a;
    public int a0;
    public mfa b;
    public String b0;
    public cl1 c;
    public wk1 c0;
    public iua d;
    public boolean d0;
    public ee0 e;
    public boolean e0;
    public xa1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public al1 h;
    public boolean h0;
    public ond i0;
    public final ArrayList j0;
    public tn6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public bl1 r;
    public TLRPC.VideoSize r0;
    public final je0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final c06 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public xfe x0;
    public TLRPC.FileLocation y;
    public df y0;
    public final uk1 z0;

    public el1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        byte b = 1;
        this.n0 = true;
        byte b2 = 0;
        this.z0 = new uk1(this, b2);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new je0((bqd) null);
            this.w = new c06(1, true, true);
            qwc qwcVar = new qwc();
            qwcVar.username = "1";
            qwcVar.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(qwcVar, new vk1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                u0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hxc(), new vk1(this, b2));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // b06
    public final void L(float f) {
        bl1 bl1Var = this.r;
        if (bl1Var == null) {
            return;
        }
        bl1Var.setProgress(f);
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
        bl1 bl1Var = this.r;
        if (bl1Var == null) {
            return;
        }
        bl1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.b7));
        hashSet.add(Integer.valueOf(fqd.a7));
        hashSet.add(Integer.valueOf(fqd.F6));
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new zk1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        cl1 cl1Var;
        final el1 el1Var = this;
        cl1 cl1Var2 = el1Var.c;
        if (cl1Var2 != null) {
            cl1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        el1Var.setHasOwnBackground(true);
        el1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        el1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(el1Var, (byte) 23));
        o3b o3bVar = el1Var.simpleActionBar;
        int i = el1Var.l0;
        el1Var.a = o3bVar.D(1, oo6.M0(i == 0 ? 2131751676 : el1Var.x0 == null ? 2131747819 : 2131751277, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        el1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        mfa mfaVar = new mfa(context, el1Var.O, el1Var.resourceProvider, false);
        el1Var.b = mfaVar;
        mfaVar.setFillViewport(true);
        el1Var.b.setDrawBackground(true);
        el1Var.b.setOverScrollMode(0);
        el1Var.b.addView(el1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            el1Var.simpleActionBar.setTitle(oo6.M0(2131747920, null));
            z01 z01Var = new z01(el1Var, context, c6 == true ? 1 : 0);
            z01Var.setOnTouchListener(new s8((byte) 24));
            z01Var.addView(el1Var.b, hyg.g());
            el1Var.fragmentView = z01Var;
            FrameLayout frameLayout = new FrameLayout(context);
            el1Var.O.addView(frameLayout, hyg.o(-1, -2));
            ee0 ee0Var = new ee0(b2, context, el1Var);
            el1Var.e = ee0Var;
            ee0Var.setRoundRadius(an.M(32.0f));
            je0 je0Var = el1Var.s;
            je0Var.j(5L, null, null, null);
            el1Var.e.setImageDrawable(je0Var);
            ee0 ee0Var2 = el1Var.e;
            boolean z = oo6.a0;
            frameLayout.addView(ee0Var2, hyg.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            xa1 xa1Var = new xa1((Object) el1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            el1Var.f = xa1Var;
            xa1Var.setContentDescription(oo6.M0(2131752136, null));
            xa1 xa1Var2 = el1Var.f;
            boolean z2 = oo6.a0;
            frameLayout.addView(xa1Var2, hyg.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            el1Var.f.setOnClickListener(new xk1(el1Var, c4 == true ? 1 : 0));
            el1Var.N = new qi9(R.raw.camera, an.M(60.0f), an.M(60.0f), false, null);
            al1 al1Var = new al1(b, context, el1Var);
            el1Var.h = al1Var;
            al1Var.setScaleType(ImageView.ScaleType.CENTER);
            el1Var.h.setAnimation(el1Var.N);
            el1Var.h.setEnabled(false);
            el1Var.h.setClickable(false);
            el1Var.h.setPadding(an.M(0.0f), 0, 0, an.M(1.0f));
            al1 al1Var2 = el1Var.h;
            boolean z3 = oo6.a0;
            frameLayout.addView(al1Var2, hyg.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            bl1 bl1Var = new bl1(el1Var, context, b);
            el1Var.r = bl1Var;
            bl1Var.setSize(an.M(30.0f));
            el1Var.r.setProgressColor(-1);
            el1Var.r.setNoProgress(false);
            bl1 bl1Var2 = el1Var.r;
            boolean z4 = oo6.a0;
            frameLayout.addView(bl1Var2, hyg.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            el1Var.q0(false, false);
            cl1 cl1Var3 = new cl1(context, z01Var, el1Var, 0, false, null, (byte) 0);
            el1Var = el1Var;
            el1Var.c = cl1Var3;
            cl1Var3.N = true;
            cl1Var3.setHint(oo6.M0(2131751047, null));
            String str = el1Var.I;
            if (str != null) {
                el1Var.c.setText(str);
                el1Var.I = null;
            }
            el1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            el1Var.c.getEditText().setSingleLine(true);
            el1Var.c.getEditText().setImeOptions(5);
            el1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(el1Var) { // from class: yk1
                public final /* synthetic */ el1 b;

                {
                    this.b = el1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    el1 el1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(el1Var2.c.getEditText().getText())) {
                                el1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                el1Var2.p0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            el1Var.c.getEditText().addTextChangedListener(new dl1(el1Var, b));
            cl1 cl1Var4 = el1Var.c;
            boolean z5 = oo6.a0;
            frameLayout.addView(cl1Var4, hyg.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            el1Var.O.addView(new iua(context, (dd9) null), hyg.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            el1Var.O.addView(frameLayout2, hyg.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            el1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            hrd.D(el1Var.x, fqd.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = el1Var.x;
            int i2 = fqd.A6;
            hrd.X(editTextBoldCursor2, i2, null);
            el1Var.x.setBackgroundDrawable(null);
            el1Var.x.setPadding(0, 0, 0, an.M(6.0f));
            el1Var.x.setGravity(oo6.a0 ? 5 : 3);
            el1Var.x.setInputType(180225);
            el1Var.x.setImeOptions(6);
            el1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(q28.E1)});
            el1Var.x.setHint(oo6.M0(2131751382, null));
            hrd.v(el1Var.x, i2, null);
            el1Var.x.setCursorSize(an.M(20.0f));
            el1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(el1Var.x, hyg.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = el1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(el1Var) { // from class: yk1
                public final /* synthetic */ el1 b;

                {
                    this.b = el1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    el1 el1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(el1Var2.c.getEditText().getText())) {
                                el1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                el1Var2.p0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            ond ondVar = new ond(context, el1Var.resourceProvider);
            el1Var.X = ondVar;
            ondVar.setText(oo6.M0(2131751385, null));
            el1Var.O.addView(el1Var.X, hyg.o(-1, -2));
            r3b r3bVar = el1Var.a;
            if (r3bVar != null && i == 0 && (cl1Var = el1Var.c) != null) {
                r3bVar.a(cl1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(el1Var.b, hyg.g());
            el1Var.fragmentView = frameLayout3;
            wp7 messagesController = el1Var.getMessagesController();
            long j = el1Var.m0;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
            boolean z6 = O0 != null && (!xg2.T(O0) || xg2.n0(O0));
            el1Var.M = z6;
            el1Var.simpleActionBar.setTitle(oo6.M0(z6 ? 2131749042 : 2131752222, null));
            mr5 mr5Var = new mr5(context, 23);
            el1Var.K = mr5Var;
            mr5Var.setHeight(46);
            el1Var.K.setText(oo6.M0(el1Var.M ? 2131749033 : 2131752200, null));
            el1Var.O.addView(el1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            el1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            el1Var.O.addView(el1Var.J, hyg.o(-1, -2));
            el1Var.U = new wi9(context, false);
            Boolean bool = el1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                el1Var.e0 = true;
            }
            boolean z7 = el1Var.M;
            wi9 wi9Var = el1Var.U;
            if (z7) {
                wi9Var.b(oo6.M0(2131748277, null), oo6.M0(2131748276, null), false, !el1Var.e0);
            } else {
                wi9Var.b(oo6.M0(2131752247, null), oo6.M0(2131752244, null), false, !el1Var.e0);
            }
            el1Var.U.setOnClickListener(new xk1(el1Var, b2));
            if (bool == null || bool.booleanValue()) {
                el1Var.J.addView(el1Var.U, hyg.o(-1, -2));
            }
            el1Var.V = new wi9(context, false);
            if (bool != null && bool.booleanValue()) {
                el1Var.e0 = false;
            }
            boolean z8 = el1Var.M;
            wi9 wi9Var2 = el1Var.V;
            if (z8) {
                wi9Var2.b(oo6.M0(2131748280, null), oo6.M0(2131748279, null), false, el1Var.e0);
            } else {
                wi9Var2.b(oo6.M0(2131752258, null), oo6.M0(2131752257, null), false, el1Var.e0);
            }
            el1Var.V.setOnClickListener(new xk1(el1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                el1Var.J.addView(el1Var.V, hyg.o(-1, -2));
            }
            iua iuaVar = new iua(context, (dd9) null);
            el1Var.d = iuaVar;
            el1Var.O.addView(iuaVar, hyg.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            el1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            el1Var.O.addView(el1Var.Q, hyg.o(-1, -2));
            mr5 mr5Var2 = new mr5(context, 23);
            el1Var.Z = mr5Var2;
            el1Var.Q.addView(mr5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            el1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            el1Var.Q.addView(el1Var.R, hyg.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            el1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(wp7.w1(el1Var.currentAccount).S2 + "/");
            el1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = el1Var.L;
            int i3 = fqd.B6;
            hrd.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = el1Var.L;
            int i4 = fqd.A6;
            hrd.X(editTextBoldCursor6, i4, null);
            el1Var.L.setMaxLines(1);
            el1Var.L.setLines(1);
            el1Var.L.setEnabled(false);
            el1Var.L.setBackgroundDrawable(null);
            el1Var.L.setPadding(0, 0, 0, 0);
            el1Var.L.setSingleLine(true);
            el1Var.L.setInputType(163840);
            el1Var.L.setImeOptions(6);
            el1Var.R.addView(el1Var.L, hyg.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            el1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            hrd.D(el1Var.x, i3, null);
            hrd.X(el1Var.x, i4, null);
            el1Var.x.setMaxLines(1);
            el1Var.x.setLines(1);
            el1Var.x.setBackgroundDrawable(null);
            el1Var.x.setPadding(0, 0, 0, 0);
            el1Var.x.setSingleLine(true);
            el1Var.x.setInputType(163872);
            el1Var.x.setImeOptions(6);
            el1Var.x.setHint(oo6.M0(2131752190, null));
            hrd.v(el1Var.x, i4, null);
            el1Var.x.setCursorSize(an.M(20.0f));
            el1Var.x.setCursorWidth(1.5f);
            el1Var.R.addView(el1Var.x, hyg.o(-1, 36));
            el1Var.x.addTextChangedListener(new dl1(el1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            el1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            el1Var.Q.addView(el1Var.S, hyg.o(-1, -2));
            hi6 hi6Var = new hi6(context, el1Var, null, true, xg2.T(el1Var.getMessagesController().O0(Long.valueOf(j))));
            el1Var.T = hi6Var;
            hi6Var.b(true);
            el1Var.T.e(0, null, false);
            el1Var.S.addView(el1Var.T);
            rh1 rh1Var = new rh1((byte) (c == true ? 1 : 0), context, (Object) el1Var);
            el1Var.Y = rh1Var;
            hrd.G(rh1Var, fqd.D6, null);
            hrd.C(el1Var.Y, fqd.E6, null);
            el1Var.Y.setTextSize(1, 15.0f);
            el1Var.Y.setGravity(oo6.a0 ? 5 : 3);
            el1Var.Y.setVisibility(8);
            el1Var.Y.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
            el1Var.Q.addView(el1Var.Y, hyg.t(-2, -2, oo6.a0 ? 5 : 3, 20, 3, 20, 7));
            ond ondVar2 = new ond(context, el1Var.resourceProvider);
            el1Var.W = ondVar2;
            el1Var.O.addView(ondVar2, hyg.o(-1, -2));
            tn6 tn6Var = new tn6(context);
            el1Var.k0 = tn6Var;
            el1Var.O.addView(tn6Var, hyg.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            el1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            el1Var.O.addView(el1Var.P, hyg.o(-1, -2));
            ond ondVar3 = new ond(context, el1Var.resourceProvider);
            el1Var.i0 = ondVar3;
            el1Var.O.addView(ondVar3, hyg.o(-1, -2));
            el1Var.u0();
        }
        return el1Var.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.U) {
            df dfVar = this.y0;
            if (dfVar != null) {
                try {
                    dfVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
            t0(false);
            this.v0 = false;
            return;
        }
        if (i == q28.T) {
            df dfVar2 = this.y0;
            if (dfVar2 != null) {
                try {
                    dfVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    lk4.g(e2, true);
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
                wp7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            el1 el1Var = new el1(bundle);
            el1Var.x0 = this.x0;
            presentFragment(el1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        c06 c06Var = this.w;
        if (c06Var == null || !c06Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        c06 c06Var = this.w;
        return (c06Var == null || dialog != c06Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cl1 cl1Var = this.c;
        int i = fqd.e6;
        arrayList.add(new jrd(cl1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        cl1 cl1Var2 = this.c;
        int i2 = fqd.f6;
        arrayList.add(new jrd(cl1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = fqd.c6;
        arrayList.add(new jrd(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(this.k0, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, fqd.b6));
        arrayList.add(new jrd(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i3));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int v0 = fqd.v0(null, fqd.O7, false) + ((fqd.v0(null, fqd.N7, false) + ((fqd.v0(null, fqd.M7, false) + ((fqd.v0(null, fqd.L7, false) + ((fqd.v0(null, fqd.K7, false) + ((fqd.v0(null, fqd.J7, false) + ((fqd.v0(null, fqd.I7, false) + (fqd.v0(null, fqd.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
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

    public final void k0(String str) {
        byte b = 0;
        if (str == null || str.length() <= 0) {
            this.Y.setVisibility(8);
        } else {
            this.Y.setVisibility(0);
        }
        wk1 wk1Var = this.c0;
        if (wk1Var != null) {
            an.r(wk1Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(oo6.M0(2131748548, null));
                rh1 rh1Var = this.Y;
                int i = fqd.j7;
                rh1Var.setTag(Integer.valueOf(i));
                hrd.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(oo6.M0(2131748544, null));
                    rh1 rh1Var2 = this.Y;
                    int i3 = fqd.j7;
                    rh1Var2.setTag(Integer.valueOf(i3));
                    hrd.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(oo6.M0(2131748548, null));
                    rh1 rh1Var3 = this.Y;
                    int i4 = fqd.j7;
                    rh1Var3.setTag(Integer.valueOf(i4));
                    hrd.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(oo6.M0(2131748546, null));
            rh1 rh1Var4 = this.Y;
            int i5 = fqd.j7;
            rh1Var4.setTag(Integer.valueOf(i5));
            hrd.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        rh1 rh1Var5 = this.Y;
        if (length > 32) {
            rh1Var5.setText(oo6.M0(2131748547, null));
            rh1 rh1Var6 = this.Y;
            int i6 = fqd.j7;
            rh1Var6.setTag(Integer.valueOf(i6));
            hrd.X(this.Y, i6, null);
            return;
        }
        rh1Var5.setText(oo6.M0(2131748561, null));
        rh1 rh1Var7 = this.Y;
        int i7 = fqd.z6;
        rh1Var7.setTag(Integer.valueOf(i7));
        hrd.X(this.Y, i7, null);
        this.b0 = str;
        wk1 wk1Var2 = new wk1(this, str, b);
        this.c0 = wk1Var2;
        an.i3(wk1Var2, 300L);
    }

    public final void l0(String str) {
        qwc qwcVar = new qwc();
        qwcVar.username = str;
        qwcVar.channel = wp7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(qwcVar, new aq0((Object) this, (Object) str, (Object) qwcVar, (byte) 14), 2);
    }

    public final void m0(TLRPC.Chat chat) {
        tyc tycVar = new tyc();
        tycVar.channel = wp7.k1(chat);
        tycVar.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tycVar, new vk1(this, (byte) 2), 64);
    }

    public final void n0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            dfVar.X = an.X2(oo6.a0("RevokeLinkAlert", null, 2131745583, wp7.w1(i).S2 + "/" + xg2.K(currentChannel, false), currentChannel.title));
        } else {
            dfVar.X = an.X2(oo6.a0("RevokeLinkAlertChannel", null, 2131745582, wp7.w1(i).S2 + "/" + xg2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.j(oo6.M0(2131745585, null), new z21((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(dfVar);
    }

    public final /* synthetic */ void o0(df dfVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        t0(false);
        dfVar.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        c06 c06Var = this.w;
        if (c06Var != null) {
            c06Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        cl1 cl1Var = this.c;
        if (cl1Var == null || !cl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        cl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.T);
        q28.f(this.currentAccount).b(this, q28.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            wp7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                c5d c5dVar = new c5d();
                c5dVar.peer = getMessagesController().n1(-j);
                c5dVar.admin_id = getMessagesController().u1(getUserConfig().f());
                c5dVar.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(c5dVar, new vk1(this, (byte) 3));
            }
        }
        c06 c06Var = this.w;
        if (c06Var != null) {
            c06Var.a = this;
            c06Var.b = this;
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
        q28.f(this.currentAccount).n(this, q28.T);
        q28.f(this.currentAccount).n(this, q28.U);
        c06 c06Var = this.w;
        if (c06Var != null) {
            c06Var.c();
        }
        an.C2(getParentActivity(), this.classGuid);
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            cl1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            cl1Var.u();
        }
        c06 c06Var = this.w;
        if (c06Var != null) {
            c06Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        c06 c06Var = this.w;
        if (c06Var != null) {
            c06Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            cl1Var.v();
        }
        an.a3(getParentActivity(), this.classGuid);
        c06 c06Var = this.w;
        if (c06Var != null) {
            c06Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            j0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            tn6 tn6Var = this.k0;
            if (tn6Var == null || tn6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(fqd.v0(null, fqd.b6, false));
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        cl1 cl1Var = this.c;
        u04 u04Var = cl1Var.a;
        u04Var.requestFocus();
        z04 z04Var = cl1Var.T;
        if (z04Var != null) {
            ((s42) ((xef) z04Var).b).v(u04Var);
        } else {
            an.J3(u04Var);
        }
    }

    public final void p0() {
        uk1 uk1Var = this.z0;
        int i = this.l0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.v0) {
                    r0();
                    return;
                }
                if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    an.E3(this.c);
                    return;
                }
                this.v0 = true;
                an.i3(uk1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(wp7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (z) {
                xfe xfeVar = this.x0;
                if (xfeVar != null) {
                    xfeVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = oo6.M0(2131752245, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131752246, null);
                    alertDialog$Builder.j(oo6.M0(2131751964, null), null);
                    showDialog(dfVar);
                    return;
                }
                if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    an.E3(this.Y);
                    return;
                }
                an.i3(uk1Var, 200L);
                wp7 w1 = wp7.w1(this.currentAccount);
                String str = this.b0;
                uk1 uk1Var2 = new uk1(this, (byte) 3);
                uk1 uk1Var3 = new uk1(this, (byte) 4);
                tyc tycVar = new tyc();
                long j2 = this.m0;
                tycVar.channel = w1.j1(j2);
                tycVar.username = str;
                w1.getConnectionsManager().sendRequest(tycVar, new qm7(w1, j2, str, uk1Var2, this, tycVar, uk1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new to5(bundle), true);
            }
        }
    }

    public final void q0(boolean z, boolean z2) {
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
            al1 al1Var = this.h;
            if (z) {
                al1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            al1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            al1 al1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(al1Var2, (Property<al1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<bl1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            al1 al1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(al1Var3, (Property<al1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<bl1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new a8((byte) 12, (Object) this, z));
        this.n.start();
    }

    public final void r0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131744285, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131744286, null);
        alertDialog$Builder.j(oo6.M0(2131742658, null), null);
        alertDialog$Builder.g(oo6.M0(2131744294, null), new te1((Object) this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            c06 c06Var = this.w;
            if (c06Var != null) {
                c06Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                cl1 cl1Var = this.c;
                if (cl1Var != null) {
                    cl1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0() {
        if (getParentActivity() == null) {
            return;
        }
        ih6 ih6Var = new ih6(2, this.currentAccount, null, getParentActivity(), this);
        ih6Var.p2 = true;
        ih6Var.B2 = new uk1(this, (byte) 2);
        showDialog(ih6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            c06 c06Var = this.w;
            if (c06Var != null && (str = c06Var.f) != null) {
                bundle.putString("path", str);
            }
            cl1 cl1Var = this.c;
            if (cl1Var != null) {
                String obj = cl1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0(boolean z) {
        if (!z) {
            an.r(this.z0);
        }
        r3b r3bVar = this.a;
        if (r3bVar != null) {
            r3bVar.b(z);
        }
    }

    public final void u0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.e0 || this.n0) {
            ond ondVar = this.W;
            int i2 = fqd.v6;
            ondVar.setTag(Integer.valueOf(i2));
            hrd.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            ond ondVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                ondVar2.setText(oo6.M0(z2 ? 2131748278 : 2131748275, null));
                this.Z.setText(this.e0 ? oo6.M0(2131752334, null) : oo6.M0(2131752316, null));
            } else {
                ondVar2.setText(oo6.M0(z2 ? 2131752256 : 2131752191, null));
                this.Z.setText(this.e0 ? oo6.M0(2131752334, null) : oo6.M0(2131752316, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : an.M(7.0f));
            hi6 hi6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            hi6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            rh1 rh1Var = this.Y;
            if (!this.e0 && rh1Var.length() != 0) {
                i = 0;
            }
            rh1Var.setVisibility(i);
        } else {
            this.W.setText(oo6.M0(2131752476, null));
            ond ondVar3 = this.W;
            int i3 = fqd.j7;
            ondVar3.setTag(Integer.valueOf(i3));
            hrd.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            tn6 tn6Var = this.k0;
            if (z3) {
                tn6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                tn6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        an.x1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // b06
    public final void a0() {
    }
}
