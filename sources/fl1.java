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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fl1 extends e implements a38, d06 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public or5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public qj9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public ji6 T;
    public wj9 U;
    public wj9 V;
    public xod W;
    public xod X;
    public sh1 Y;
    public or5 Z;
    public q4b a;
    public int a0;
    public lga b;
    public String b0;
    public dl1 c;
    public xk1 c0;
    public iva d;
    public boolean d0;
    public ee0 e;
    public boolean e0;
    public ya1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public bl1 h;
    public boolean h0;
    public xod i0;
    public final ArrayList j0;
    public vn6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public cl1 r;
    public TLRPC.VideoSize r0;
    public final je0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final e06 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public jhe x0;
    public TLRPC.FileLocation y;
    public df y0;
    public final vk1 z0;

    public fl1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        byte b = 1;
        this.n0 = true;
        byte b2 = 0;
        this.z0 = new vk1(this, b2);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new je0((krd) null);
            this.w = new e06(1, true, true);
            yxc yxcVar = new yxc();
            yxcVar.username = "1";
            yxcVar.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(yxcVar, new wk1(this, b));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                u0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new pyc(), new wk1(this, b2));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // d06
    public final boolean A() {
        return false;
    }

    @Override // d06
    public final void L(float f) {
        cl1 cl1Var = this.r;
        if (cl1Var == null) {
            return;
        }
        cl1Var.setProgress(f);
    }

    @Override // d06
    public final void U(boolean z, boolean z2) {
        cl1 cl1Var = this.r;
        if (cl1Var == null) {
            return;
        }
        cl1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.b7));
        hashSet.add(Integer.valueOf(ord.a7));
        hashSet.add(Integer.valueOf(ord.F6));
    }

    @Override // d06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        dl1 dl1Var;
        final fl1 fl1Var = this;
        dl1 dl1Var2 = fl1Var.c;
        if (dl1Var2 != null) {
            dl1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        fl1Var.setHasOwnBackground(true);
        fl1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        fl1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(fl1Var, (byte) 23));
        n4b n4bVar = fl1Var.simpleActionBar;
        int i = fl1Var.l0;
        fl1Var.a = n4bVar.D(1, qo6.M0(i == 0 ? 2131751676 : fl1Var.x0 == null ? 2131747819 : 2131751277, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        fl1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        lga lgaVar = new lga(context, fl1Var.O, fl1Var.resourceProvider, false);
        fl1Var.b = lgaVar;
        lgaVar.setFillViewport(true);
        fl1Var.b.setDrawBackground(true);
        fl1Var.b.setOverScrollMode(0);
        fl1Var.b.addView(fl1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            fl1Var.simpleActionBar.setTitle(qo6.M0(2131747920, null));
            z01 z01Var = new z01(fl1Var, context, c6 == true ? 1 : 0);
            z01Var.setOnTouchListener(new s8((byte) 24));
            z01Var.addView(fl1Var.b, tzg.g());
            fl1Var.fragmentView = z01Var;
            FrameLayout frameLayout = new FrameLayout(context);
            fl1Var.O.addView(frameLayout, tzg.o(-1, -2));
            ee0 ee0Var = new ee0(b2, context, fl1Var);
            fl1Var.e = ee0Var;
            ee0Var.setRoundRadius(an.M(32.0f));
            je0 je0Var = fl1Var.s;
            je0Var.j(5L, null, null, null);
            fl1Var.e.setImageDrawable(je0Var);
            ee0 ee0Var2 = fl1Var.e;
            boolean z = qo6.a0;
            frameLayout.addView(ee0Var2, tzg.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            ya1 ya1Var = new ya1((Object) fl1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            fl1Var.f = ya1Var;
            ya1Var.setContentDescription(qo6.M0(2131752136, null));
            ya1 ya1Var2 = fl1Var.f;
            boolean z2 = qo6.a0;
            frameLayout.addView(ya1Var2, tzg.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            fl1Var.f.setOnClickListener(new yk1(fl1Var, c4 == true ? 1 : 0));
            fl1Var.N = new qj9(R.raw.camera, an.M(60.0f), an.M(60.0f), false, null);
            bl1 bl1Var = new bl1(b, context, fl1Var);
            fl1Var.h = bl1Var;
            bl1Var.setScaleType(ImageView.ScaleType.CENTER);
            fl1Var.h.setAnimation(fl1Var.N);
            fl1Var.h.setEnabled(false);
            fl1Var.h.setClickable(false);
            fl1Var.h.setPadding(an.M(0.0f), 0, 0, an.M(1.0f));
            bl1 bl1Var2 = fl1Var.h;
            boolean z3 = qo6.a0;
            frameLayout.addView(bl1Var2, tzg.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            cl1 cl1Var = new cl1(fl1Var, context, b);
            fl1Var.r = cl1Var;
            cl1Var.setSize(an.M(30.0f));
            fl1Var.r.setProgressColor(-1);
            fl1Var.r.setNoProgress(false);
            cl1 cl1Var2 = fl1Var.r;
            boolean z4 = qo6.a0;
            frameLayout.addView(cl1Var2, tzg.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            fl1Var.q0(false, false);
            dl1 dl1Var3 = new dl1(context, z01Var, fl1Var, 0, false, null, (byte) 0);
            fl1Var = fl1Var;
            fl1Var.c = dl1Var3;
            dl1Var3.N = true;
            dl1Var3.setHint(qo6.M0(2131751047, null));
            String str = fl1Var.I;
            if (str != null) {
                fl1Var.c.setText(str);
                fl1Var.I = null;
            }
            fl1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            fl1Var.c.getEditText().setSingleLine(true);
            fl1Var.c.getEditText().setImeOptions(5);
            fl1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(fl1Var) { // from class: zk1
                public final /* synthetic */ fl1 b;

                {
                    this.b = fl1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    fl1 fl1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(fl1Var2.c.getEditText().getText())) {
                                fl1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                fl1Var2.p0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            fl1Var.c.getEditText().addTextChangedListener(new el1(fl1Var, b));
            dl1 dl1Var4 = fl1Var.c;
            boolean z5 = qo6.a0;
            frameLayout.addView(dl1Var4, tzg.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            fl1Var.O.addView(new iva(context, (de9) null), tzg.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            fl1Var.O.addView(frameLayout2, tzg.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            fl1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            qsd.D(fl1Var.x, ord.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = fl1Var.x;
            int i2 = ord.A6;
            qsd.X(editTextBoldCursor2, i2, null);
            fl1Var.x.setBackgroundDrawable(null);
            fl1Var.x.setPadding(0, 0, 0, an.M(6.0f));
            fl1Var.x.setGravity(qo6.a0 ? 5 : 3);
            fl1Var.x.setInputType(180225);
            fl1Var.x.setImeOptions(6);
            fl1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(e38.E1)});
            fl1Var.x.setHint(qo6.M0(2131751382, null));
            qsd.v(fl1Var.x, i2, null);
            fl1Var.x.setCursorSize(an.M(20.0f));
            fl1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(fl1Var.x, tzg.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = fl1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(fl1Var) { // from class: zk1
                public final /* synthetic */ fl1 b;

                {
                    this.b = fl1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    fl1 fl1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(fl1Var2.c.getEditText().getText())) {
                                fl1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                fl1Var2.p0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            xod xodVar = new xod(context, fl1Var.resourceProvider);
            fl1Var.X = xodVar;
            xodVar.setText(qo6.M0(2131751385, null));
            fl1Var.O.addView(fl1Var.X, tzg.o(-1, -2));
            q4b q4bVar = fl1Var.a;
            if (q4bVar != null && i == 0 && (dl1Var = fl1Var.c) != null) {
                q4bVar.a(dl1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(fl1Var.b, tzg.g());
            fl1Var.fragmentView = frameLayout3;
            kq7 messagesController = fl1Var.getMessagesController();
            long j = fl1Var.m0;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
            boolean z6 = O0 != null && (!yg2.T(O0) || yg2.n0(O0));
            fl1Var.M = z6;
            fl1Var.simpleActionBar.setTitle(qo6.M0(z6 ? 2131749042 : 2131752222, null));
            or5 or5Var = new or5(context, 23);
            fl1Var.K = or5Var;
            or5Var.setHeight(46);
            fl1Var.K.setText(qo6.M0(fl1Var.M ? 2131749033 : 2131752200, null));
            fl1Var.O.addView(fl1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            fl1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            fl1Var.O.addView(fl1Var.J, tzg.o(-1, -2));
            fl1Var.U = new wj9(context, false);
            Boolean bool = fl1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                fl1Var.e0 = true;
            }
            boolean z7 = fl1Var.M;
            wj9 wj9Var = fl1Var.U;
            if (z7) {
                wj9Var.b(qo6.M0(2131748277, null), qo6.M0(2131748276, null), false, !fl1Var.e0);
            } else {
                wj9Var.b(qo6.M0(2131752247, null), qo6.M0(2131752244, null), false, !fl1Var.e0);
            }
            fl1Var.U.setOnClickListener(new yk1(fl1Var, b2));
            if (bool == null || bool.booleanValue()) {
                fl1Var.J.addView(fl1Var.U, tzg.o(-1, -2));
            }
            fl1Var.V = new wj9(context, false);
            if (bool != null && bool.booleanValue()) {
                fl1Var.e0 = false;
            }
            boolean z8 = fl1Var.M;
            wj9 wj9Var2 = fl1Var.V;
            if (z8) {
                wj9Var2.b(qo6.M0(2131748280, null), qo6.M0(2131748279, null), false, fl1Var.e0);
            } else {
                wj9Var2.b(qo6.M0(2131752258, null), qo6.M0(2131752257, null), false, fl1Var.e0);
            }
            fl1Var.V.setOnClickListener(new yk1(fl1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                fl1Var.J.addView(fl1Var.V, tzg.o(-1, -2));
            }
            iva ivaVar = new iva(context, (de9) null);
            fl1Var.d = ivaVar;
            fl1Var.O.addView(ivaVar, tzg.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            fl1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            fl1Var.O.addView(fl1Var.Q, tzg.o(-1, -2));
            or5 or5Var2 = new or5(context, 23);
            fl1Var.Z = or5Var2;
            fl1Var.Q.addView(or5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            fl1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            fl1Var.Q.addView(fl1Var.R, tzg.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            fl1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(kq7.w1(fl1Var.currentAccount).S2 + "/");
            fl1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = fl1Var.L;
            int i3 = ord.B6;
            qsd.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = fl1Var.L;
            int i4 = ord.A6;
            qsd.X(editTextBoldCursor6, i4, null);
            fl1Var.L.setMaxLines(1);
            fl1Var.L.setLines(1);
            fl1Var.L.setEnabled(false);
            fl1Var.L.setBackgroundDrawable(null);
            fl1Var.L.setPadding(0, 0, 0, 0);
            fl1Var.L.setSingleLine(true);
            fl1Var.L.setInputType(163840);
            fl1Var.L.setImeOptions(6);
            fl1Var.R.addView(fl1Var.L, tzg.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            fl1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            qsd.D(fl1Var.x, i3, null);
            qsd.X(fl1Var.x, i4, null);
            fl1Var.x.setMaxLines(1);
            fl1Var.x.setLines(1);
            fl1Var.x.setBackgroundDrawable(null);
            fl1Var.x.setPadding(0, 0, 0, 0);
            fl1Var.x.setSingleLine(true);
            fl1Var.x.setInputType(163872);
            fl1Var.x.setImeOptions(6);
            fl1Var.x.setHint(qo6.M0(2131752190, null));
            qsd.v(fl1Var.x, i4, null);
            fl1Var.x.setCursorSize(an.M(20.0f));
            fl1Var.x.setCursorWidth(1.5f);
            fl1Var.R.addView(fl1Var.x, tzg.o(-1, 36));
            fl1Var.x.addTextChangedListener(new el1(fl1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            fl1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            fl1Var.Q.addView(fl1Var.S, tzg.o(-1, -2));
            ji6 ji6Var = new ji6(context, fl1Var, null, true, yg2.T(fl1Var.getMessagesController().O0(Long.valueOf(j))));
            fl1Var.T = ji6Var;
            ji6Var.b(true);
            fl1Var.T.e(0, null, false);
            fl1Var.S.addView(fl1Var.T);
            sh1 sh1Var = new sh1((byte) (c == true ? 1 : 0), context, (Object) fl1Var);
            fl1Var.Y = sh1Var;
            qsd.G(sh1Var, ord.D6, null);
            qsd.C(fl1Var.Y, ord.E6, null);
            fl1Var.Y.setTextSize(1, 15.0f);
            fl1Var.Y.setGravity(qo6.a0 ? 5 : 3);
            fl1Var.Y.setVisibility(8);
            fl1Var.Y.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
            fl1Var.Q.addView(fl1Var.Y, tzg.t(-2, -2, qo6.a0 ? 5 : 3, 20, 3, 20, 7));
            xod xodVar2 = new xod(context, fl1Var.resourceProvider);
            fl1Var.W = xodVar2;
            fl1Var.O.addView(xodVar2, tzg.o(-1, -2));
            vn6 vn6Var = new vn6(context);
            fl1Var.k0 = vn6Var;
            fl1Var.O.addView(vn6Var, tzg.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            fl1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            fl1Var.O.addView(fl1Var.P, tzg.o(-1, -2));
            xod xodVar3 = new xod(context, fl1Var.resourceProvider);
            fl1Var.i0 = xodVar3;
            fl1Var.O.addView(xodVar3, tzg.o(-1, -2));
            fl1Var.u0();
        }
        return fl1Var.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.U) {
            df dfVar = this.y0;
            if (dfVar != null) {
                try {
                    dfVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
            t0(false);
            this.v0 = false;
            return;
        }
        if (i == e38.T) {
            df dfVar2 = this.y0;
            if (dfVar2 != null) {
                try {
                    dfVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    mk4.g(e2, true);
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
                kq7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            fl1 fl1Var = new fl1(bundle);
            fl1Var.x0 = this.x0;
            presentFragment(fl1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        e06 e06Var = this.w;
        if (e06Var == null || !e06Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        e06 e06Var = this.w;
        return (e06Var == null || dialog != e06Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // d06
    public final boolean g() {
        return true;
    }

    @Override // d06
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override // d06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lga getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        dl1 dl1Var = this.c;
        int i = ord.e6;
        arrayList.add(new ssd(dl1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        dl1 dl1Var2 = this.c;
        int i2 = ord.f6;
        arrayList.add(new ssd(dl1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = ord.c6;
        arrayList.add(new ssd(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.k0, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int v0 = ord.v0(null, ord.O7, false) + ((ord.v0(null, ord.N7, false) + ((ord.v0(null, ord.M7, false) + ((ord.v0(null, ord.L7, false) + ((ord.v0(null, ord.K7, false) + ((ord.v0(null, ord.J7, false) + ((ord.v0(null, ord.I7, false) + (ord.v0(null, ord.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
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
        xk1 xk1Var = this.c0;
        if (xk1Var != null) {
            an.r(xk1Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(qo6.M0(2131748548, null));
                sh1 sh1Var = this.Y;
                int i = ord.j7;
                sh1Var.setTag(Integer.valueOf(i));
                qsd.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(qo6.M0(2131748544, null));
                    sh1 sh1Var2 = this.Y;
                    int i3 = ord.j7;
                    sh1Var2.setTag(Integer.valueOf(i3));
                    qsd.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(qo6.M0(2131748548, null));
                    sh1 sh1Var3 = this.Y;
                    int i4 = ord.j7;
                    sh1Var3.setTag(Integer.valueOf(i4));
                    qsd.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(qo6.M0(2131748546, null));
            sh1 sh1Var4 = this.Y;
            int i5 = ord.j7;
            sh1Var4.setTag(Integer.valueOf(i5));
            qsd.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        sh1 sh1Var5 = this.Y;
        if (length > 32) {
            sh1Var5.setText(qo6.M0(2131748547, null));
            sh1 sh1Var6 = this.Y;
            int i6 = ord.j7;
            sh1Var6.setTag(Integer.valueOf(i6));
            qsd.X(this.Y, i6, null);
            return;
        }
        sh1Var5.setText(qo6.M0(2131748561, null));
        sh1 sh1Var7 = this.Y;
        int i7 = ord.z6;
        sh1Var7.setTag(Integer.valueOf(i7));
        qsd.X(this.Y, i7, null);
        this.b0 = str;
        xk1 xk1Var2 = new xk1(this, str, b);
        this.c0 = xk1Var2;
        an.i3(xk1Var2, 300L);
    }

    public final void l0(String str) {
        yxc yxcVar = new yxc();
        yxcVar.username = str;
        yxcVar.channel = kq7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(yxcVar, new aq0((Object) this, (Object) str, (Object) yxcVar, (byte) 14), 2);
    }

    public final void m0(TLRPC.Chat chat) {
        b0d b0dVar = new b0d();
        b0dVar.channel = kq7.k1(chat);
        b0dVar.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(b0dVar, new wk1(this, (byte) 2), 64);
    }

    public final void n0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            dfVar.X = an.X2(qo6.a0("RevokeLinkAlert", null, 2131745583, kq7.w1(i).S2 + "/" + yg2.K(currentChannel, false), currentChannel.title));
        } else {
            dfVar.X = an.X2(qo6.a0("RevokeLinkAlertChannel", null, 2131745582, kq7.w1(i).S2 + "/" + yg2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131745585, null), new a31((Object) this, (Object) currentChannel, (byte) 10));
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
        e06 e06Var = this.w;
        if (e06Var != null) {
            e06Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        dl1 dl1Var = this.c;
        if (dl1Var == null || !dl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        dl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.T);
        e38.f(this.currentAccount).b(this, e38.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            kq7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                k6d k6dVar = new k6d();
                k6dVar.peer = getMessagesController().n1(-j);
                k6dVar.admin_id = getMessagesController().u1(getUserConfig().f());
                k6dVar.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(k6dVar, new wk1(this, (byte) 3));
            }
        }
        e06 e06Var = this.w;
        if (e06Var != null) {
            e06Var.a = this;
            e06Var.b = this;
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
        e38.f(this.currentAccount).n(this, e38.T);
        e38.f(this.currentAccount).n(this, e38.U);
        e06 e06Var = this.w;
        if (e06Var != null) {
            e06Var.c();
        }
        an.C2(getParentActivity(), this.classGuid);
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            dl1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            dl1Var.u();
        }
        e06 e06Var = this.w;
        if (e06Var != null) {
            e06Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e06 e06Var = this.w;
        if (e06Var != null) {
            e06Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        dl1 dl1Var = this.c;
        if (dl1Var != null) {
            dl1Var.v();
        }
        an.a3(getParentActivity(), this.classGuid);
        e06 e06Var = this.w;
        if (e06Var != null) {
            e06Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            j0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            vn6 vn6Var = this.k0;
            if (vn6Var == null || vn6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(ord.v0(null, ord.b6, false));
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        dl1 dl1Var = this.c;
        v04 v04Var = dl1Var.a;
        v04Var.requestFocus();
        a14 a14Var = dl1Var.T;
        if (a14Var != null) {
            ((t42) ((mgf) a14Var).b).v(v04Var);
        } else {
            an.J3(v04Var);
        }
    }

    public final void p0() {
        vk1 vk1Var = this.z0;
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
                an.i3(vk1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(kq7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (z) {
                jhe jheVar = this.x0;
                if (jheVar != null) {
                    jheVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qo6.M0(2131752245, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131752246, null);
                    alertDialog$Builder.j(qo6.M0(2131751964, null), null);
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
                an.i3(vk1Var, 200L);
                kq7 w1 = kq7.w1(this.currentAccount);
                String str = this.b0;
                vk1 vk1Var2 = new vk1(this, (byte) 3);
                vk1 vk1Var3 = new vk1(this, (byte) 4);
                b0d b0dVar = new b0d();
                long j2 = this.m0;
                b0dVar.channel = w1.j1(j2);
                b0dVar.username = str;
                w1.getConnectionsManager().sendRequest(b0dVar, new fn7(w1, j2, str, vk1Var2, this, b0dVar, vk1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new vo5(bundle), true);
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
            bl1 bl1Var = this.h;
            if (z) {
                bl1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            bl1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            bl1 bl1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(bl1Var2, (Property<bl1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<cl1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            bl1 bl1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(bl1Var3, (Property<bl1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<cl1, Float>) property2, 0.0f));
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
        String M0 = qo6.M0(2131744285, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131744286, null);
        alertDialog$Builder.j(qo6.M0(2131742658, null), null);
        alertDialog$Builder.g(qo6.M0(2131744294, null), new ue1((Object) this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            e06 e06Var = this.w;
            if (e06Var != null) {
                e06Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                dl1 dl1Var = this.c;
                if (dl1Var != null) {
                    dl1Var.setText(string);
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
        kh6 kh6Var = new kh6(2, this.currentAccount, null, getParentActivity(), this);
        kh6Var.p2 = true;
        kh6Var.B2 = new vk1(this, (byte) 2);
        showDialog(kh6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            e06 e06Var = this.w;
            if (e06Var != null && (str = e06Var.f) != null) {
                bundle.putString("path", str);
            }
            dl1 dl1Var = this.c;
            if (dl1Var != null) {
                String obj = dl1Var.getText().toString();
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
        q4b q4bVar = this.a;
        if (q4bVar != null) {
            q4bVar.b(z);
        }
    }

    public final void u0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.e0 || this.n0) {
            xod xodVar = this.W;
            int i2 = ord.v6;
            xodVar.setTag(Integer.valueOf(i2));
            qsd.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            xod xodVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                xodVar2.setText(qo6.M0(z2 ? 2131748278 : 2131748275, null));
                this.Z.setText(this.e0 ? qo6.M0(2131752334, null) : qo6.M0(2131752316, null));
            } else {
                xodVar2.setText(qo6.M0(z2 ? 2131752256 : 2131752191, null));
                this.Z.setText(this.e0 ? qo6.M0(2131752334, null) : qo6.M0(2131752316, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : an.M(7.0f));
            ji6 ji6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            ji6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            sh1 sh1Var = this.Y;
            if (!this.e0 && sh1Var.length() != 0) {
                i = 0;
            }
            sh1Var.setVisibility(i);
        } else {
            this.W.setText(qo6.M0(2131752476, null));
            xod xodVar3 = this.W;
            int i3 = ord.j7;
            xodVar3.setTag(Integer.valueOf(i3));
            qsd.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            vn6 vn6Var = this.k0;
            if (z3) {
                vn6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                vn6Var.setVisibility(8);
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

    @Override // d06
    public final void a0() {
    }
}
