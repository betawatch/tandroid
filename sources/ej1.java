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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ej1 extends e implements ss7, gr5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public xi5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public a79 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public w86 T;
    public g79 U;
    public g79 V;
    public hse W;
    public hse X;
    public wf1 Y;
    public xi5 Z;
    public soa a;
    public int a0;
    public l2a b;
    public String b0;
    public cj1 c;
    public p11 c0;
    public iga d;
    public boolean d0;
    public jd0 e;
    public boolean e0;
    public i91 f;
    public boolean f0;
    public kxb g0;
    public aj1 h;
    public boolean h0;
    public hse i0;
    public final ArrayList j0;
    public fe6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public k1c p0;
    public k1c q0;
    public bj1 r;
    public dbd r0;
    public final nd0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final hr5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public rjf x0;
    public TLRPC.FileLocation y;
    public bf y0;
    public final vi1 z0;

    public ej1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new vi1(this, (byte) 4);
        byte b = 0;
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new nd0((wue) null);
            this.w = new hr5(1, true, true);
            y1e y1eVar = new y1e();
            y1eVar.username = "1";
            y1eVar.channel = new e0c();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(y1eVar, new wi1(this, (byte) 2));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new p2e(), new wi1(this, b));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    @Override // gr5
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1((e) this, k1cVar, k1cVar2, dbdVar, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override // gr5
    public final void M(float f) {
        bj1 bj1Var = this.r;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(f);
    }

    @Override // gr5
    public final void V(boolean z, boolean z2) {
        bj1 bj1Var = this.r;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.F6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        cj1 cj1Var;
        final ej1 ej1Var = this;
        cj1 cj1Var2 = ej1Var.c;
        if (cj1Var2 != null) {
            cj1Var2.q();
        }
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        ej1Var.setHasOwnBackground(true);
        ej1Var.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ej1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(ej1Var, (byte) 23));
        poa poaVar = ej1Var.simpleActionBar;
        int i = ej1Var.l0;
        ej1Var.a = poaVar.D(1, rf6.M0(i == 0 ? 2131751676 : ej1Var.x0 == null ? 2131747786 : 2131751277, null), null, null);
        t1 t1Var = new t1(context, (byte) 12);
        ej1Var.O = t1Var;
        t1Var.setOrientation(1);
        final byte b = 0;
        l2a l2aVar = new l2a(context, ej1Var.O, ej1Var.resourceProvider, false);
        ej1Var.b = l2aVar;
        l2aVar.setFillViewport(true);
        ej1Var.b.setDrawBackground(true);
        ej1Var.b.setOverScrollMode(0);
        ej1Var.b.addView(ej1Var.O, new FrameLayout.LayoutParams(-1, -2));
        byte b2 = 2;
        if (i == 0) {
            ej1Var.simpleActionBar.setTitle(rf6.M0(2131747887, null));
            oz0 oz0Var = new oz0(ej1Var, context, c6 == true ? 1 : 0);
            oz0Var.setOnTouchListener(new s8((byte) 24));
            oz0Var.addView(ej1Var.b, g2i.g());
            ej1Var.fragmentView = oz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            ej1Var.O.addView(frameLayout, g2i.o(-1, -2));
            jd0 jd0Var = new jd0(b2, context, ej1Var);
            ej1Var.e = jd0Var;
            jd0Var.setRoundRadius(pm.M(32.0f));
            nd0 nd0Var = ej1Var.s;
            nd0Var.j(5L, null, null, null);
            ej1Var.e.setImageDrawable(nd0Var);
            jd0 jd0Var2 = ej1Var.e;
            boolean z = rf6.a0;
            frameLayout.addView(jd0Var2, g2i.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            i91 i91Var = new i91((Object) ej1Var, context, (Object) paint, (byte) (c5 == true ? 1 : 0));
            ej1Var.f = i91Var;
            i91Var.setContentDescription(rf6.M0(2131752136, null));
            i91 i91Var2 = ej1Var.f;
            boolean z2 = rf6.a0;
            frameLayout.addView(i91Var2, g2i.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
            ej1Var.f.setOnClickListener(new yi1(ej1Var, c4 == true ? 1 : 0));
            ej1Var.N = new a79(R.raw.camera, pm.M(60.0f), pm.M(60.0f), false, null);
            aj1 aj1Var = new aj1(b, context, ej1Var);
            ej1Var.h = aj1Var;
            aj1Var.setScaleType(ImageView.ScaleType.CENTER);
            ej1Var.h.setAnimation(ej1Var.N);
            ej1Var.h.setEnabled(false);
            ej1Var.h.setClickable(false);
            ej1Var.h.setPadding(pm.M(0.0f), 0, 0, pm.M(1.0f));
            aj1 aj1Var2 = ej1Var.h;
            boolean z3 = rf6.a0;
            frameLayout.addView(aj1Var2, g2i.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
            bj1 bj1Var = new bj1(ej1Var, context, b);
            ej1Var.r = bj1Var;
            bj1Var.setSize(pm.M(30.0f));
            ej1Var.r.setProgressColor(-1);
            ej1Var.r.setNoProgress(false);
            bj1 bj1Var2 = ej1Var.r;
            boolean z4 = rf6.a0;
            frameLayout.addView(bj1Var2, g2i.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
            ej1Var.p0(false, false);
            cj1 cj1Var3 = new cj1(context, oz0Var, ej1Var, 0, false, null, (byte) 0);
            ej1Var = ej1Var;
            ej1Var.c = cj1Var3;
            cj1Var3.N = true;
            cj1Var3.setHint(rf6.M0(2131751047, null));
            String str = ej1Var.I;
            if (str != null) {
                ej1Var.c.setText(str);
                ej1Var.I = null;
            }
            ej1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ej1Var.c.getEditText().setSingleLine(true);
            ej1Var.c.getEditText().setImeOptions(5);
            ej1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ej1Var) { // from class: zi1
                public final /* synthetic */ ej1 b;

                {
                    this.b = ej1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    byte b3 = b;
                    ej1 ej1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i2 == 5 && !TextUtils.isEmpty(ej1Var2.c.getEditText().getText())) {
                                ej1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i2 == 6) {
                                ej1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            ej1Var.c.getEditText().addTextChangedListener(new dj1(ej1Var, b));
            cj1 cj1Var4 = ej1Var.c;
            boolean z5 = rf6.a0;
            frameLayout.addView(cj1Var4, g2i.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
            ej1Var.O.addView(new iga(context, (dd8) null), g2i.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            ej1Var.O.addView(frameLayout2, g2i.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ej1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            bwe.D(ej1Var.x, ave.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = ej1Var.x;
            int i2 = ave.A6;
            bwe.X(editTextBoldCursor2, i2, null);
            ej1Var.x.setBackgroundDrawable(null);
            ej1Var.x.setPadding(0, 0, 0, pm.M(6.0f));
            ej1Var.x.setGravity(rf6.a0 ? 5 : 3);
            ej1Var.x.setInputType(180225);
            ej1Var.x.setImeOptions(6);
            ej1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ws7.E1)});
            ej1Var.x.setHint(rf6.M0(2131751382, null));
            bwe.v(ej1Var.x, i2, null);
            ej1Var.x.setCursorSize(pm.M(20.0f));
            ej1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(ej1Var.x, g2i.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            EditTextBoldCursor editTextBoldCursor3 = ej1Var.x;
            final char c7 = c3 == true ? 1 : 0;
            editTextBoldCursor3.setOnEditorActionListener(new TextView.OnEditorActionListener(ej1Var) { // from class: zi1
                public final /* synthetic */ ej1 b;

                {
                    this.b = ej1Var;
                }

                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i22, KeyEvent keyEvent) {
                    byte b3 = c7;
                    ej1 ej1Var2 = this.b;
                    switch (b3) {
                        case 0:
                            if (i22 == 5 && !TextUtils.isEmpty(ej1Var2.c.getEditText().getText())) {
                                ej1Var2.x.requestFocus();
                                break;
                            }
                            break;
                        default:
                            if (i22 == 6) {
                                ej1Var2.o0();
                                break;
                            }
                            break;
                    }
                    return true;
                }
            });
            hse hseVar = new hse(context, ej1Var.resourceProvider);
            ej1Var.X = hseVar;
            hseVar.setText(rf6.M0(2131751385, null));
            ej1Var.O.addView(ej1Var.X, g2i.o(-1, -2));
            soa soaVar = ej1Var.a;
            if (soaVar != null && i == 0 && (cj1Var = ej1Var.c) != null) {
                soaVar.a(cj1Var.a.length() > 0, false);
            }
        } else if (i == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(ej1Var.b, g2i.g());
            ej1Var.fragmentView = frameLayout3;
            gg7 messagesController = ej1Var.getMessagesController();
            long j = ej1Var.m0;
            iqb O0 = messagesController.O0(Long.valueOf(j));
            boolean z6 = O0 != null && (!gd2.T(O0) || gd2.n0(O0));
            ej1Var.M = z6;
            ej1Var.simpleActionBar.setTitle(rf6.M0(z6 ? 2131749042 : 2131752222, null));
            xi5 xi5Var = new xi5(context, 23);
            ej1Var.K = xi5Var;
            xi5Var.setHeight(46);
            ej1Var.K.setText(rf6.M0(ej1Var.M ? 2131749033 : 2131752200, null));
            ej1Var.O.addView(ej1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            ej1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            ej1Var.O.addView(ej1Var.J, g2i.o(-1, -2));
            ej1Var.U = new g79(context, false);
            Boolean bool = ej1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                ej1Var.e0 = true;
            }
            boolean z7 = ej1Var.M;
            g79 g79Var = ej1Var.U;
            if (z7) {
                g79Var.b(rf6.M0(2131748244, null), rf6.M0(2131748243, null), false, !ej1Var.e0);
            } else {
                g79Var.b(rf6.M0(2131752247, null), rf6.M0(2131752244, null), false, !ej1Var.e0);
            }
            ej1Var.U.setOnClickListener(new yi1(ej1Var, b2));
            if (bool == null || bool.booleanValue()) {
                ej1Var.J.addView(ej1Var.U, g2i.o(-1, -2));
            }
            ej1Var.V = new g79(context, false);
            if (bool != null && bool.booleanValue()) {
                ej1Var.e0 = false;
            }
            boolean z8 = ej1Var.M;
            g79 g79Var2 = ej1Var.V;
            if (z8) {
                g79Var2.b(rf6.M0(2131748247, null), rf6.M0(2131748246, null), false, ej1Var.e0);
            } else {
                g79Var2.b(rf6.M0(2131752258, null), rf6.M0(2131752257, null), false, ej1Var.e0);
            }
            ej1Var.V.setOnClickListener(new yi1(ej1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ej1Var.J.addView(ej1Var.V, g2i.o(-1, -2));
            }
            iga igaVar = new iga(context, (dd8) null);
            ej1Var.d = igaVar;
            ej1Var.O.addView(igaVar, g2i.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            ej1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            ej1Var.O.addView(ej1Var.Q, g2i.o(-1, -2));
            xi5 xi5Var2 = new xi5(context, 23);
            ej1Var.Z = xi5Var2;
            ej1Var.Q.addView(xi5Var2);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ej1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            ej1Var.Q.addView(ej1Var.R, g2i.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            ej1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(gg7.w1(ej1Var.currentAccount).S2 + "/");
            ej1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = ej1Var.L;
            int i3 = ave.B6;
            bwe.D(editTextBoldCursor5, i3, null);
            EditTextBoldCursor editTextBoldCursor6 = ej1Var.L;
            int i4 = ave.A6;
            bwe.X(editTextBoldCursor6, i4, null);
            ej1Var.L.setMaxLines(1);
            ej1Var.L.setLines(1);
            ej1Var.L.setEnabled(false);
            ej1Var.L.setBackgroundDrawable(null);
            ej1Var.L.setPadding(0, 0, 0, 0);
            ej1Var.L.setSingleLine(true);
            ej1Var.L.setInputType(163840);
            ej1Var.L.setImeOptions(6);
            ej1Var.R.addView(ej1Var.L, g2i.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            ej1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            bwe.D(ej1Var.x, i3, null);
            bwe.X(ej1Var.x, i4, null);
            ej1Var.x.setMaxLines(1);
            ej1Var.x.setLines(1);
            ej1Var.x.setBackgroundDrawable(null);
            ej1Var.x.setPadding(0, 0, 0, 0);
            ej1Var.x.setSingleLine(true);
            ej1Var.x.setInputType(163872);
            ej1Var.x.setImeOptions(6);
            ej1Var.x.setHint(rf6.M0(2131752190, null));
            bwe.v(ej1Var.x, i4, null);
            ej1Var.x.setCursorSize(pm.M(20.0f));
            ej1Var.x.setCursorWidth(1.5f);
            ej1Var.R.addView(ej1Var.x, g2i.o(-1, 36));
            ej1Var.x.addTextChangedListener(new dj1(ej1Var, c2 == true ? 1 : 0));
            LinearLayout linearLayout4 = new LinearLayout(context);
            ej1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            ej1Var.Q.addView(ej1Var.S, g2i.o(-1, -2));
            w86 w86Var = new w86(context, ej1Var, null, true, gd2.T(ej1Var.getMessagesController().O0(Long.valueOf(j))));
            ej1Var.T = w86Var;
            w86Var.b(true);
            ej1Var.T.e(0, null, false);
            ej1Var.S.addView(ej1Var.T);
            wf1 wf1Var = new wf1((byte) (c == true ? 1 : 0), context, (Object) ej1Var);
            ej1Var.Y = wf1Var;
            bwe.G(wf1Var, ave.D6, null);
            bwe.C(ej1Var.Y, ave.E6, null);
            ej1Var.Y.setTextSize(1, 15.0f);
            ej1Var.Y.setGravity(rf6.a0 ? 5 : 3);
            ej1Var.Y.setVisibility(8);
            ej1Var.Y.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
            ej1Var.Q.addView(ej1Var.Y, g2i.t(-2, -2, rf6.a0 ? 5 : 3, 20, 3, 20, 7));
            hse hseVar2 = new hse(context, ej1Var.resourceProvider);
            ej1Var.W = hseVar2;
            ej1Var.O.addView(hseVar2, g2i.o(-1, -2));
            fe6 fe6Var = new fe6(context);
            ej1Var.k0 = fe6Var;
            ej1Var.O.addView(fe6Var, g2i.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            ej1Var.P = linearLayout5;
            linearLayout5.setOrientation(1);
            ej1Var.O.addView(ej1Var.P, g2i.o(-1, -2));
            hse hseVar3 = new hse(context, ej1Var.resourceProvider);
            ej1Var.i0 = hseVar3;
            ej1Var.O.addView(hseVar3, g2i.o(-1, -2));
            ej1Var.t0();
        }
        return ej1Var.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.U) {
            bf bfVar = this.y0;
            if (bfVar != null) {
                try {
                    bfVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
            return;
        }
        if (i == ws7.T) {
            bf bfVar2 = this.y0;
            if (bfVar2 != null) {
                try {
                    bfVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    qe4.g(e2, true);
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
                gg7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            ej1 ej1Var = new ej1(bundle);
            ej1Var.x0 = this.x0;
            presentFragment(ej1Var, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        hr5 hr5Var = this.w;
        if (hr5Var == null || !hr5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        hr5 hr5Var = this.w;
        return (hr5Var == null || dialog != hr5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // gr5
    public final boolean e() {
        return true;
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l2a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cj1 cj1Var = this.c;
        int i = ave.e6;
        arrayList.add(new dwe(cj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        cj1 cj1Var2 = this.c;
        int i2 = ave.f6;
        arrayList.add(new dwe(cj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = ave.c6;
        arrayList.add(new dwe(linearLayout, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.k0, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.V, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = ave.v0(null, ave.O7, false) + ((ave.v0(null, ave.N7, false) + ((ave.v0(null, ave.M7, false) + ((ave.v0(null, ave.L7, false) + ((ave.v0(null, ave.K7, false) + ((ave.v0(null, ave.J7, false) + ((ave.v0(null, ave.I7, false) + (ave.v0(null, ave.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v0 != this.A0) {
            this.A0 = v0;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.o(nbVar.f);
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
        p11 p11Var = this.c0;
        if (p11Var != null) {
            pm.r(p11Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.Y.setText(rf6.M0(2131748545, null));
                wf1 wf1Var = this.Y;
                int i = ave.j7;
                wf1Var.setTag(Integer.valueOf(i));
                bwe.X(this.Y, i, null);
                return;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (i2 == 0 && charAt >= '0' && charAt <= '9') {
                    this.Y.setText(rf6.M0(2131748541, null));
                    wf1 wf1Var2 = this.Y;
                    int i3 = ave.j7;
                    wf1Var2.setTag(Integer.valueOf(i3));
                    bwe.X(this.Y, i3, null);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.Y.setText(rf6.M0(2131748545, null));
                    wf1 wf1Var3 = this.Y;
                    int i4 = ave.j7;
                    wf1Var3.setTag(Integer.valueOf(i4));
                    bwe.X(this.Y, i4, null);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            this.Y.setText(rf6.M0(2131748543, null));
            wf1 wf1Var4 = this.Y;
            int i5 = ave.j7;
            wf1Var4.setTag(Integer.valueOf(i5));
            bwe.X(this.Y, i5, null);
            return;
        }
        int length = str.length();
        wf1 wf1Var5 = this.Y;
        if (length > 32) {
            wf1Var5.setText(rf6.M0(2131748544, null));
            wf1 wf1Var6 = this.Y;
            int i6 = ave.j7;
            wf1Var6.setTag(Integer.valueOf(i6));
            bwe.X(this.Y, i6, null);
            return;
        }
        wf1Var5.setText(rf6.M0(2131748558, null));
        wf1 wf1Var7 = this.Y;
        int i7 = ave.z6;
        wf1Var7.setTag(Integer.valueOf(i7));
        bwe.X(this.Y, i7, null);
        this.b0 = str;
        p11 p11Var2 = new p11(this, str, (byte) 29);
        this.c0 = p11Var2;
        pm.i3(p11Var2, 300L);
    }

    public final void k0(String str) {
        y1e y1eVar = new y1e();
        y1eVar.username = str;
        y1eVar.channel = gg7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(y1eVar, new wo0((Object) this, (Object) str, (Object) y1eVar, (byte) 14), 2);
    }

    public final void l0(iqb iqbVar) {
        b4e b4eVar = new b4e();
        b4eVar.channel = gg7.k1(iqbVar);
        b4eVar.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(b4eVar, new wi1(this, (byte) 1), 64);
    }

    public final void m0(View view) {
        iqb currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            bfVar.X = pm.X2(rf6.a0("RevokeLinkAlert", null, 2131745550, gg7.w1(i).S2 + "/" + gd2.K(false, currentChannel), currentChannel.title));
        } else {
            bfVar.X = pm.X2(rf6.a0("RevokeLinkAlertChannel", null, 2131745549, gg7.w1(i).S2 + "/" + gd2.K(false, currentChannel), currentChannel.title));
        }
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131745552, null), new o11((Object) this, (Object) currentChannel, (byte) 10));
        showDialog(bfVar);
    }

    public final /* synthetic */ void n0(bf bfVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        s0(false);
        bfVar.dismiss();
    }

    public final void o0() {
        vi1 vi1Var = this.z0;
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
                    pm.E3(this.c);
                    return;
                }
                this.v0 = true;
                pm.i3(vi1Var, 200L);
                if (this.w.g()) {
                    this.u0 = true;
                    return;
                } else {
                    this.w0 = Integer.valueOf(gg7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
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
                rjf rjfVar = this.x0;
                if (rjfVar != null) {
                    rjfVar.a(this, Long.valueOf(j));
                }
            } else {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131752245, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131752246, null);
                    alertDialog$Builder.j(rf6.M0(2131751964, null), null);
                    showDialog(bfVar);
                    return;
                }
                if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    pm.E3(this.Y);
                    return;
                }
                pm.i3(vi1Var, 200L);
                gg7 w1 = gg7.w1(this.currentAccount);
                String str = this.b0;
                vi1 vi1Var2 = new vi1(this, b);
                vi1 vi1Var3 = new vi1(this, (byte) 3);
                b4e b4eVar = new b4e();
                long j2 = this.m0;
                b4eVar.channel = w1.j1(j2);
                b4eVar.username = str;
                w1.getConnectionsManager().sendRequest(b4eVar, new na7(w1, j2, str, vi1Var2, this, b4eVar, vi1Var3), 64);
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new mg5(bundle), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        cj1 cj1Var = this.c;
        if (cj1Var == null || !cj1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        cj1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.T);
        ws7.f(this.currentAccount).b(this, ws7.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            gg7 messagesController = getMessagesController();
            long j = this.m0;
            lqb P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                hae haeVar = new hae();
                haeVar.peer = getMessagesController().n1(-j);
                haeVar.admin_id = getMessagesController().u1(getUserConfig().f());
                haeVar.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(haeVar, new wi1(this, (byte) 3));
            }
        }
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.a = this;
            hr5Var.b = this;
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
        ws7.f(this.currentAccount).n(this, ws7.T);
        ws7.f(this.currentAccount).n(this, ws7.U);
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.c();
        }
        pm.C2(getParentActivity(), this.classGuid);
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.u();
        }
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.j(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.v();
        }
        pm.a3(getParentActivity(), this.classGuid);
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            fe6 fe6Var = this.k0;
            if (fe6Var == null || fe6Var.getChildCount() <= 0 || !(this.k0.getChildAt(0) instanceof RadialProgressView)) {
                return;
            }
            ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(ave.v0(null, ave.b6, false));
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.l0 == 1) {
            return;
        }
        this.c.requestFocus();
        cj1 cj1Var = this.c;
        dw3 dw3Var = cj1Var.a;
        dw3Var.requestFocus();
        iw3 iw3Var = cj1Var.T;
        if (iw3Var != null) {
            ((s12) ((jt2) iw3Var).b).v(dw3Var);
        } else {
            pm.J3(dw3Var);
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
            aj1 aj1Var = this.h;
            if (z) {
                aj1Var.setAlpha(1.0f);
                this.h.setVisibility(4);
                this.r.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            }
            aj1Var.setAlpha(1.0f);
            this.h.setVisibility(0);
            this.r.setAlpha(0.0f);
            this.r.setVisibility(4);
            return;
        }
        this.n = new AnimatorSet();
        if (z) {
            this.r.setVisibility(0);
            AnimatorSet animatorSet2 = this.n;
            aj1 aj1Var2 = this.h;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(aj1Var2, (Property<aj1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<bj1, Float>) property, 1.0f));
        } else {
            if (this.h.getVisibility() != 0) {
                this.h.setAlpha(0.0f);
            }
            this.h.setVisibility(0);
            AnimatorSet animatorSet3 = this.n;
            aj1 aj1Var3 = this.h;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(aj1Var3, (Property<aj1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<bj1, Float>) property2, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new a8((Object) this, z, (byte) 12));
        this.n.start();
    }

    public final void q0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131744250, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131744251, null);
        alertDialog$Builder.j(rf6.M0(2131742621, null), null);
        alertDialog$Builder.g(rf6.M0(2131744259, null), new xc1((Object) this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        z76 z76Var = new z76(2, this.currentAccount, null, getParentActivity(), this);
        z76Var.p2 = true;
        z76Var.B2 = new vi1(this, (byte) 1);
        showDialog(z76Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            hr5 hr5Var = this.w;
            if (hr5Var != null) {
                hr5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                cj1 cj1Var = this.c;
                if (cj1Var != null) {
                    cj1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0(boolean z) {
        if (!z) {
            pm.r(this.z0);
        }
        soa soaVar = this.a;
        if (soaVar != null) {
            soaVar.b(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            hr5 hr5Var = this.w;
            if (hr5Var != null && (str = hr5Var.f) != null) {
                bundle.putString("path", str);
            }
            cj1 cj1Var = this.c;
            if (cj1Var != null) {
                String obj = cj1Var.getText().toString();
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
            hse hseVar = this.W;
            int i2 = ave.v6;
            hseVar.setTag(Integer.valueOf(i2));
            bwe.X(this.W.getTextView(), i2, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z = this.M;
            hse hseVar2 = this.W;
            boolean z2 = this.e0;
            if (z) {
                hseVar2.setText(rf6.M0(z2 ? 2131748245 : 2131748242, null));
                this.Z.setText(this.e0 ? rf6.M0(2131752334, null) : rf6.M0(2131752316, null));
            } else {
                hseVar2.setText(rf6.M0(z2 ? 2131752256 : 2131752191, null));
                this.Z.setText(this.e0 ? rf6.M0(2131752334, null) : rf6.M0(2131752316, null));
            }
            this.R.setVisibility(this.e0 ? 8 : 0);
            this.S.setVisibility(this.e0 ? 0 : 8);
            this.Q.setPadding(0, 0, 0, this.e0 ? 0 : pm.M(7.0f));
            w86 w86Var = this.T;
            kxb kxbVar = this.g0;
            w86Var.setLink(kxbVar != null ? kxbVar.link : null);
            wf1 wf1Var = this.Y;
            if (!this.e0 && wf1Var.length() != 0) {
                i = 0;
            }
            wf1Var.setVisibility(i);
        } else {
            this.W.setText(rf6.M0(2131752476, null));
            hse hseVar3 = this.W;
            int i3 = ave.j7;
            hseVar3.setTag(Integer.valueOf(i3));
            bwe.X(this.W.getTextView(), i3, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z3 = this.h0;
            fe6 fe6Var = this.k0;
            if (z3) {
                fe6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                fe6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        pm.x1(this.x);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // gr5
    public final void b0() {
    }
}
