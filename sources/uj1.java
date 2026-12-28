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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uj1 extends e implements uv7, nu5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public zl5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public pa9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public fc6 T;
    public va9 U;
    public va9 V;
    public jge W;
    public jge X;
    public kg1 Y;
    public zl5 Z;
    public pta a;
    public int a0;
    public q6a b;
    public String b0;
    public sj1 c;
    public nj1 c0;
    public yka d;
    public boolean d0;
    public od0 e;
    public boolean e0;
    public t91 f;
    public boolean f0;
    public xzb g0;
    public qj1 h;
    public boolean h0;
    public jge i0;
    public final ArrayList j0;
    public ph6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public p3c p0;
    public p3c q0;
    public rj1 r;
    public TLRPC.VideoSize r0;
    public final sd0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final ou5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public w7f x0;
    public TLRPC.FileLocation y;
    public ze y0;
    public final lj1 z0;

    public uj1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new lj1(this, (byte) 4);
        byte b = 0;
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new sd0((wie) null);
            this.w = new ou5(1, true, true);
            bqd bqdVar = new bqd();
            bqdVar.username = "1";
            bqdVar.channel = new j2c();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(bqdVar, new mj1(this, (byte) 2));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                u0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new sqd(), new mj1(this, b));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    @Override // nu5
    public final void N(float f) {
        rj1 rj1Var = this.r;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(f);
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
        rj1 rj1Var = this.r;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.F6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        sj1 sj1Var;
        final uj1 uj1Var = this;
        sj1 sj1Var2 = uj1Var.c;
        if (sj1Var2 != null) {
            sj1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        uj1Var.setHasOwnBackground(true);
        uj1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        uj1Var.simpleActionBar.setActionBarMenuOnItemClick(new s8(uj1Var, (byte) 23));
        mta mtaVar = uj1Var.simpleActionBar;
        int i = uj1Var.l0;
        uj1Var.a = mtaVar.D(1, ki6.M0(i == 0 ? 2131751676 : uj1Var.x0 == null ? 2131747819 : 2131751277, null), null, null);
        t1 t1Var = new t1(context, (byte) 12);
        uj1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        q6a q6aVar = new q6a(context, uj1Var.O, uj1Var.resourceProvider, false);
        uj1Var.b = q6aVar;
        q6aVar.setFillViewport(true);
        uj1Var.b.setDrawBackground(true);
        uj1Var.b.setOverScrollMode(0);
        uj1Var.b.addView(uj1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            uj1Var.simpleActionBar.setTitle(ki6.M0(2131747920, null));
            zz0 zz0Var = new zz0(uj1Var, context, c6 == true ? 1 : 0);
            zz0Var.setOnTouchListener(new q8((byte) 24));
            zz0Var.addView(uj1Var.b, nqh.g());
            uj1Var.fragmentView = zz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            uj1Var.O.addView(frameLayout, nqh.o(-1, -2));
            od0 od0Var = new od0(b2, context, uj1Var);
            uj1Var.e = od0Var;
            od0Var.setRoundRadius(nm.M(32.0f));
            sd0 sd0Var = uj1Var.s;
            sd0Var.j(5L, null, null, null);
            uj1Var.e.setImageDrawable(sd0Var);
            od0 od0Var2 = uj1Var.e;
            boolean z = ki6.a0;
            frameLayout.addView(od0Var2, nqh.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            t91 t91Var = new t91((Object) uj1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            uj1Var.f = t91Var;
            t91Var.setContentDescription(ki6.M0(2131752136, null));
            t91 t91Var2 = uj1Var.f;
            boolean z2 = ki6.a0;
            frameLayout.addView(t91Var2, nqh.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            uj1Var.f.setOnClickListener(new oj1(uj1Var, c4 == true ? 1 : 0));
            uj1Var.N = new pa9(R.raw.camera, nm.M(60.0f), nm.M(60.0f), false, null);
            qj1 qj1Var = new qj1(b, context, uj1Var);
            uj1Var.h = qj1Var;
            qj1Var.setScaleType(ImageView.ScaleType.CENTER);
            uj1Var.h.setAnimation(uj1Var.N);
            uj1Var.h.setEnabled(false);
            uj1Var.h.setClickable(false);
            uj1Var.h.setPadding(nm.M(0.0f), 0, 0, nm.M(1.0f));
            qj1 qj1Var2 = uj1Var.h;
            boolean z3 = ki6.a0;
            frameLayout.addView(qj1Var2, nqh.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            rj1 rj1Var = new rj1(uj1Var, context, b);
            uj1Var.r = rj1Var;
            rj1Var.setSize(nm.M(30.0f));
            uj1Var.r.setProgressColor(-1);
            uj1Var.r.setNoProgress(false);
            rj1 rj1Var2 = uj1Var.r;
            boolean z4 = ki6.a0;
            frameLayout.addView(rj1Var2, nqh.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            uj1Var.q0(false, false);
            sj1 sj1Var3 = new sj1(context, zz0Var, uj1Var, 0, false, null, (byte) 0);
            uj1Var = uj1Var;
            uj1Var.c = sj1Var3;
            sj1Var3.N = true;
            sj1Var3.setHint(ki6.M0(2131751047, null));
            String str = uj1Var.I;
            if (str != null) {
                uj1Var.c.setText(str);
                uj1Var.I = null;
            }
            uj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            uj1Var.c.getEditText().setSingleLine(true);
            uj1Var.c.getEditText().setImeOptions(5);
            uj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(uj1Var) { // from class: pj1
                public final /* synthetic */ uj1 b;

                {
                    this.b = uj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    uj1 uj1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(uj1Var2.c.getEditText().getText())) {
                                uj1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                uj1Var2.p0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            uj1Var.c.getEditText().addTextChangedListener(new tj1(uj1Var, b));
            sj1 sj1Var4 = uj1Var.c;
            boolean z5 = ki6.a0;
            frameLayout.addView(sj1Var4, nqh.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            uj1Var.O.addView(new yka(context, (g59) null), nqh.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            uj1Var.O.addView(frameLayout2, nqh.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            uj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            cke.D(uj1Var.x, aje.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = uj1Var.x;
            int i2 = aje.A6;
            cke.X(editTextBoldCursor2, i2, null);
            uj1Var.x.setBackgroundDrawable(null);
            uj1Var.x.setPadding(0, 0, 0, nm.M(6.0f));
            uj1Var.x.setGravity(ki6.a0 ? 5 : 3);
            uj1Var.x.setInputType(180225);
            uj1Var.x.setImeOptions(6);
            uj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(yv7.E1)});
            uj1Var.x.setHint(ki6.M0(2131751382, null));
            cke.v(uj1Var.x, i2, null);
            uj1Var.x.setCursorSize(nm.M(20.0f));
            uj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(uj1Var.x, nqh.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = uj1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(uj1Var) { // from class: pj1
                public final /* synthetic */ uj1 b;

                {
                    this.b = uj1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    uj1 uj1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(uj1Var2.c.getEditText().getText())) {
                                uj1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                uj1Var2.p0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            jge jgeVar = new jge(context, uj1Var.resourceProvider);
            uj1Var.X = jgeVar;
            jgeVar.setText(ki6.M0(2131751385, null));
            uj1Var.O.addView(uj1Var.X, nqh.o(-1, -2));
            pta ptaVar = uj1Var.a;
            if (ptaVar != null && i == 0 && (sj1Var = uj1Var.c) != null) {
                ptaVar.a(sj1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(uj1Var.b, nqh.g());
            uj1Var.fragmentView = frameLayout3;
            gj7 messagesController = uj1Var.getMessagesController();
            long j = uj1Var.m0;
            tub O0 = messagesController.O0(Long.valueOf(j));
            boolean z6 = O0 != null && (!pe2.T(O0) || pe2.n0(O0));
            uj1Var.M = z6;
            uj1Var.simpleActionBar.setTitle(ki6.M0(z6 ? 2131749042 : 2131752222, null));
            zl5 zl5Var = new zl5(context, 23);
            uj1Var.K = zl5Var;
            zl5Var.setHeight(46);
            uj1Var.K.setText(ki6.M0(uj1Var.M ? 2131749033 : 2131752200, null));
            uj1Var.O.addView(uj1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            uj1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            uj1Var.O.addView(uj1Var.J, nqh.o(-1, -2));
            uj1Var.U = new va9(context, false);
            Boolean bool = uj1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                uj1Var.e0 = true;
            }
            boolean z7 = uj1Var.M;
            va9 va9Var = uj1Var.U;
            if (z7) {
                va9Var.b(ki6.M0(2131748277, null), ki6.M0(2131748276, null), false, !uj1Var.e0);
            } else {
                va9Var.b(ki6.M0(2131752247, null), ki6.M0(2131752244, null), false, !uj1Var.e0);
            }
            uj1Var.U.setOnClickListener(new oj1(uj1Var, b2));
            if (bool == null || bool.booleanValue()) {
                uj1Var.J.addView(uj1Var.U, nqh.o(-1, -2));
            }
            uj1Var.V = new va9(context, false);
            if (bool != null && bool.booleanValue()) {
                uj1Var.e0 = false;
            }
            boolean z8 = uj1Var.M;
            va9 va9Var2 = uj1Var.V;
            if (z8) {
                va9Var2.b(ki6.M0(2131748280, null), ki6.M0(2131748279, null), false, uj1Var.e0);
            } else {
                va9Var2.b(ki6.M0(2131752258, null), ki6.M0(2131752257, null), false, uj1Var.e0);
            }
            uj1Var.V.setOnClickListener(new oj1(uj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                uj1Var.J.addView(uj1Var.V, nqh.o(-1, -2));
            }
            yka ykaVar = new yka(context, (g59) null);
            uj1Var.d = ykaVar;
            uj1Var.O.addView(ykaVar, nqh.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            uj1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            uj1Var.O.addView(uj1Var.Q, nqh.o(-1, -2));
            zl5 zl5Var2 = new zl5(context, 23);
            uj1Var.Z = zl5Var2;
            uj1Var.Q.addView(zl5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            uj1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            uj1Var.Q.addView(uj1Var.R, nqh.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            uj1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(gj7.w1(uj1Var.currentAccount).S2 + "/");
            uj1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = uj1Var.L;
            int i3 = aje.B6;
            cke.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = uj1Var.L;
            int i4 = aje.A6;
            cke.X(editTextBoldCursor6, i4, null);
            uj1Var.L.setMaxLines(1);
            uj1Var.L.setLines(1);
            uj1Var.L.setEnabled(false);
            uj1Var.L.setBackgroundDrawable(null);
            uj1Var.L.setPadding(0, 0, 0, 0);
            uj1Var.L.setSingleLine(true);
            uj1Var.L.setInputType(163840);
            uj1Var.L.setImeOptions(6);
            uj1Var.R.addView(uj1Var.L, nqh.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            uj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            cke.D(uj1Var.x, i3, null);
            cke.X(uj1Var.x, i4, null);
            uj1Var.x.setMaxLines(1);
            uj1Var.x.setLines(1);
            uj1Var.x.setBackgroundDrawable(null);
            uj1Var.x.setPadding(0, 0, 0, 0);
            uj1Var.x.setSingleLine(true);
            uj1Var.x.setInputType(163872);
            uj1Var.x.setImeOptions(6);
            uj1Var.x.setHint(ki6.M0(2131752190, null));
            cke.v(uj1Var.x, i4, null);
            uj1Var.x.setCursorSize(nm.M(20.0f));
            uj1Var.x.setCursorWidth(1.5f);
            uj1Var.R.addView(uj1Var.x, nqh.o(-1, 36));
            uj1Var.x.addTextChangedListener(new tj1(uj1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            uj1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            uj1Var.Q.addView(uj1Var.S, nqh.o(-1, -2));
            fc6 fc6Var = new fc6(context, uj1Var, null, true, pe2.T(uj1Var.getMessagesController().O0(Long.valueOf(j))));
            uj1Var.T = fc6Var;
            fc6Var.b(true);
            uj1Var.T.e(0, null, false);
            uj1Var.S.addView(uj1Var.T);
            kg1 kg1Var = new kg1((byte) (c == true ? 1 : 0), context, (Object) uj1Var);
            uj1Var.Y = kg1Var;
            cke.G(kg1Var, aje.D6, null);
            cke.C(uj1Var.Y, aje.E6, null);
            uj1Var.Y.setTextSize(1, 15.0f);
            uj1Var.Y.setGravity(ki6.a0 ? 5 : 3);
            uj1Var.Y.setVisibility(8);
            uj1Var.Y.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
            uj1Var.Q.addView(uj1Var.Y, nqh.t(-2, -2, ki6.a0 ? 5 : 3, 20, 3, 20, 7));
            jge jgeVar2 = new jge(context, uj1Var.resourceProvider);
            uj1Var.W = jgeVar2;
            uj1Var.O.addView(jgeVar2, nqh.o(-1, -2));
            ph6 ph6Var = new ph6(context);
            uj1Var.k0 = ph6Var;
            uj1Var.O.addView(ph6Var, nqh.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            uj1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            uj1Var.O.addView(uj1Var.P, nqh.o(-1, -2));
            jge jgeVar3 = new jge(context, uj1Var.resourceProvider);
            uj1Var.i0 = jgeVar3;
            uj1Var.O.addView(jgeVar3, nqh.o(-1, -2));
            uj1Var.u0();
        }
        return uj1Var.fragmentView;
    }

    @Override // nu5
    public final boolean d() {
        return true;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.U) {
            ze zeVar = this.y0;
            if (zeVar != null) {
                try {
                    zeVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            t0(false);
            this.v0 = false;
            return;
        }
        if (i == yv7.T) {
            ze zeVar2 = this.y0;
            if (zeVar2 != null) {
                try {
                    zeVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
                gj7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            uj1 uj1Var = new uj1(bundle);
            uj1Var.x0 = this.x0;
            presentFragment(uj1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        ou5 ou5Var = this.w;
        if (ou5Var == null || !ou5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        ou5 ou5Var = this.w;
        return (ou5Var == null || dialog != ou5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sj1 sj1Var = this.c;
        int i = aje.e6;
        arrayList.add(new eke(sj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        sj1 sj1Var2 = this.c;
        int i2 = aje.f6;
        arrayList.add(new eke(sj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = aje.c6;
        arrayList.add(new eke(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.k0, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int v0 = aje.v0(null, aje.O7, false) + ((aje.v0(null, aje.N7, false) + ((aje.v0(null, aje.M7, false) + ((aje.v0(null, aje.L7, false) + ((aje.v0(null, aje.K7, false) + ((aje.v0(null, aje.J7, false) + ((aje.v0(null, aje.I7, false) + (aje.v0(null, aje.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v0 != this.A0) {
            this.A0 = v0;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof lb) {
                        lb lbVar = (lb) childAt;
                        lbVar.d.o(lbVar.f);
                        lbVar.a.invalidate();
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
        nj1 nj1Var = this.c0;
        if (nj1Var != null) {
            nm.r(nj1Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(ki6.M0(2131748548, null));
                kg1 kg1Var = this.Y;
                int i = aje.j7;
                kg1Var.setTag(Integer.valueOf(i));
                cke.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(ki6.M0(2131748544, null));
                    kg1 kg1Var2 = this.Y;
                    int i3 = aje.j7;
                    kg1Var2.setTag(Integer.valueOf(i3));
                    cke.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(ki6.M0(2131748548, null));
                    kg1 kg1Var3 = this.Y;
                    int i4 = aje.j7;
                    kg1Var3.setTag(Integer.valueOf(i4));
                    cke.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(ki6.M0(2131748546, null));
            kg1 kg1Var4 = this.Y;
            int i5 = aje.j7;
            kg1Var4.setTag(Integer.valueOf(i5));
            cke.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        kg1 kg1Var5 = this.Y;
        if (length > 32) {
            kg1Var5.setText(ki6.M0(2131748547, null));
            kg1 kg1Var6 = this.Y;
            int i6 = aje.j7;
            kg1Var6.setTag(Integer.valueOf(i6));
            cke.X(this.Y, i6, null);
            return;
        }
        kg1Var5.setText(ki6.M0(2131748561, null));
        kg1 kg1Var7 = this.Y;
        int i7 = aje.z6;
        kg1Var7.setTag(Integer.valueOf(i7));
        cke.X(this.Y, i7, null);
        this.b0 = str;
        nj1 nj1Var2 = new nj1(this, str, b);
        this.c0 = nj1Var2;
        nm.i3(nj1Var2, 300L);
    }

    public final void l0(String str) {
        bqd bqdVar = new bqd();
        bqdVar.username = str;
        bqdVar.channel = gj7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(bqdVar, new dp0((Object) this, (Object) str, (Object) bqdVar, (byte) 14), 2);
    }

    public final void m0(tub tubVar) {
        esd esdVar = new esd();
        esdVar.channel = gj7.k1(tubVar);
        esdVar.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(esdVar, new mj1(this, (byte) 1), 64);
    }

    public final void n0(View view) {
        tub currentChannel = ((lb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            zeVar.X = nm.X2(ki6.a0("RevokeLinkAlert", null, 2131745583, gj7.w1(i).S2 + "/" + pe2.K(currentChannel, false), currentChannel.title));
        } else {
            zeVar.X = nm.X2(ki6.a0("RevokeLinkAlertChannel", null, 2131745582, gj7.w1(i).S2 + "/" + pe2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131745585, null), new y11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(zeVar);
    }

    public final /* synthetic */ void o0(ze zeVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        t0(false);
        zeVar.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        sj1 sj1Var = this.c;
        if (sj1Var == null || !sj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        sj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.T);
        yv7.f(this.currentAccount).b(this, yv7.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            gj7 messagesController = getMessagesController();
            long j = this.m0;
            vub P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                lyd lydVar = new lyd();
                lydVar.peer = getMessagesController().n1(-j);
                lydVar.admin_id = getMessagesController().u1(getUserConfig().f());
                lydVar.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(lydVar, new mj1(this, (byte) 3));
            }
        }
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.a = this;
            ou5Var.b = this;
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
        yv7.f(this.currentAccount).n(this, yv7.T);
        yv7.f(this.currentAccount).n(this, yv7.U);
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.c();
        }
        nm.C2(getParentActivity(), this.classGuid);
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.u();
        }
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.v();
        }
        nm.a3(getParentActivity(), this.classGuid);
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            j0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            ph6 ph6Var = this.k0;
            if (ph6Var == null || ph6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(aje.v0(null, aje.b6, false));
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        sj1 sj1Var = this.c;
        tx3 tx3Var = sj1Var.a;
        tx3Var.requestFocus();
        yx3 yx3Var = sj1Var.T;
        if (yx3Var != null) {
            ((v22) ((pp6) yx3Var).b).v(tx3Var);
        } else {
            nm.J3(tx3Var);
        }
    }

    @Override // nu5
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1((e) this, p3cVar, p3cVar2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    public final void p0() {
        lj1 lj1Var = this.z0;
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
                    nm.E3(this.c);
                    return;
                }
                this.v0 = true;
                nm.i3(lj1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(gj7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            boolean z = this.e0;
            byte b = 2;
            long j = this.m0;
            if (z) {
                w7f w7fVar = this.x0;
                if (w7fVar != null) {
                    w7fVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131752245, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131752246, null);
                    alertDialog$Builder.j(ki6.M0(2131751964, null), null);
                    showDialog(zeVar);
                    return;
                }
                if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    nm.E3(this.Y);
                    return;
                }
                nm.i3(lj1Var, 200L);
                gj7 w1 = gj7.w1(this.currentAccount);
                String str = this.b0;
                lj1 lj1Var2 = new lj1(this, b);
                lj1 lj1Var3 = new lj1(this, (byte) 3);
                esd esdVar = new esd();
                long j2 = this.m0;
                esdVar.channel = w1.j1(j2);
                esdVar.username = str;
                w1.getConnectionsManager().sendRequest(esdVar, new fe7(w1, j2, str, lj1Var2, this, esdVar, lj1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new jj5(bundle), true);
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
            qj1 qj1Var = this.h;
            if (z) {
                qj1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            qj1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            qj1 qj1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(qj1Var2, (Property<qj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<rj1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            qj1 qj1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(qj1Var3, (Property<qj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<rj1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new y7((Object) this, z, (byte) 12));
        this.n.start();
    }

    public final void r0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131744285, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131744286, null);
        alertDialog$Builder.j(ki6.M0(2131742658, null), null);
        alertDialog$Builder.g(ki6.M0(2131744294, null), new ld1((Object) this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            ou5 ou5Var = this.w;
            if (ou5Var != null) {
                ou5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                sj1 sj1Var = this.c;
                if (sj1Var != null) {
                    sj1Var.setText(string);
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
        gb6 gb6Var = new gb6(2, this.currentAccount, null, getParentActivity(), this);
        gb6Var.p2 = true;
        gb6Var.B2 = new lj1(this, (byte) 1);
        showDialog(gb6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            ou5 ou5Var = this.w;
            if (ou5Var != null && (str = ou5Var.f) != null) {
                bundle.putString("path", str);
            }
            sj1 sj1Var = this.c;
            if (sj1Var != null) {
                String obj = sj1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0(boolean z) {
        if (!z) {
            nm.r(this.z0);
        }
        pta ptaVar = this.a;
        if (ptaVar != null) {
            ptaVar.b(z);
        }
    }

    public final void u0() {
        if (this.d == null) {
            return;
        }
        int i = 8;
        if (this.e0 || this.n0) {
            jge jgeVar = this.W;
            int i2 = aje.v6;
            jgeVar.setTag(Integer.valueOf(i2));
            cke.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            jge jgeVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                jgeVar2.setText(ki6.M0(z2 ? 2131748278 : 2131748275, null));
                this.Z.setText(this.e0 ? ki6.M0(2131752334, null) : ki6.M0(2131752316, null));
            } else {
                jgeVar2.setText(ki6.M0(z2 ? 2131752256 : 2131752191, null));
                this.Z.setText(this.e0 ? ki6.M0(2131752334, null) : ki6.M0(2131752316, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : nm.M(7.0f));
            fc6 fc6Var = this.T;
            xzb xzbVar = this.g0;
            fc6Var.setLink(xzbVar != null ? xzbVar.link : null);
            kg1 kg1Var = this.Y;
            if (!this.e0 && kg1Var.length() != 0) {
                i = 0;
            }
            kg1Var.setVisibility(i);
        } else {
            this.W.setText(ki6.M0(2131752476, null));
            jge jgeVar3 = this.W;
            int i3 = aje.j7;
            jgeVar3.setTag(Integer.valueOf(i3));
            cke.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            ph6 ph6Var = this.k0;
            if (z3) {
                ph6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                ph6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        nm.x1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // nu5
    public final void c0() {
    }
}
