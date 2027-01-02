// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kd0 extends e {
    public static final int[][] i0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] j0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public j11 L;
    public gd0 M;
    public vb1 N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public final Paint R;
    public int S;
    public boolean T;
    public xc0 U;
    public final hp5 V;
    public boolean W;
    public TextView X;
    public TextView Y;
    public final jp5 Z;
    public bd0 a;
    public int a0;
    public dd0 b;
    public final Paint b0;
    public int c;
    public ju8 c0;
    public int d;
    public vja d0;
    public View e;
    public en0 e0;
    public boolean f;
    public float f0;
    public final pk6 g0;
    public boolean h;
    public fd0 h0;
    public boolean n;
    public rve r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public e61 y;

    public kd0(jp5 jp5Var, hp5 hp5Var) {
        super(null);
        this.R = new Paint();
        this.T = true;
        this.b0 = new Paint();
        this.f0 = -1.0f;
        this.g0 = new pk6(this, (byte) 7);
        this.Z = jp5Var;
        this.V = hp5Var;
    }

    public final void A0(hbd hbdVar) {
        fd0 fd0Var = new fd0();
        fd0Var.c = im2.p(hbdVar.background_colors.get(0).intValue(), jq7.d4);
        fd0Var.d = hbdVar.background_colors.size() > 1 ? im2.p(hbdVar.background_colors.get(1).intValue(), jq7.d4) : 0;
        fd0Var.e = hbdVar.background_colors.size() > 2 ? im2.p(hbdVar.background_colors.get(2).intValue(), jq7.d4) : 0;
        fd0Var.f = hbdVar.background_colors.size() > 3 ? im2.p(hbdVar.background_colors.get(3).intValue(), jq7.d4) : 0;
        this.a.b(fd0Var, false);
        B0();
        dsb dsbVar = null;
        if (hbdVar instanceof jbd) {
            w0(false, ((jbd) hbdVar).emoji_id, null);
        } else {
            kbd kbdVar = new kbd();
            jpd o0 = ut6.e0(this.currentAccount).o0(kbdVar.stickerset, false);
            if (o0 != null) {
                for (int i = 0; i < o0.documents.size(); i++) {
                    if (o0.documents.get(i).id == kbdVar.sticker_id) {
                        dsbVar = o0.documents.get(i);
                    }
                }
            }
            w0(false, 0L, dsbVar);
        }
        this.M.I1(fd0Var);
        this.b.setForUser(true);
    }

    public final void B0() {
        boolean t0 = t0();
        if (this.x != t0) {
            e61 e61Var = this.y;
            this.x = t0;
            e61Var.i(t0 ? this.w : this.s, true, true);
        }
    }

    public final void C0() {
        bd0 bd0Var;
        ju8 ju8Var = this.c0;
        if (ju8Var == null || (bd0Var = this.a) == null) {
            return;
        }
        float f = this.W ? 0.0f : bd0Var.s.c * (1.0f - this.Q);
        float f2 = 1.0f - f;
        if (this.f0 != f2) {
            this.f0 = f2;
            if (ju8Var.m != f2) {
                ju8Var.m = f2;
                ju8Var.b();
            }
            this.simpleActionBar.d0(im2.f(f, getThemedColor(eve.A6), -1), false);
            this.simpleActionBar.i0();
        }
        this.d0.c(f > 0.5f, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131746812, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        sja sjaVar = this.simpleActionBar;
        byte b = 2;
        hp5 hp5Var = this.V;
        vja D = sjaVar.D(1, (hp5Var == null || hp5Var.c != 2) ? md6.M0(2131745042, null) : md6.M0(2131743759, null), null, null);
        this.d0 = D;
        byte b2 = 0;
        D.a(true, false);
        this.d0.c(false, false);
        this.r = new rve(b, getParentActivity(), this);
        ad0 ad0Var = new ad0(this, context);
        fwe.h(eve.U6, null, ad0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, pm.m, 0, 0);
        this.r.setOrientation(1);
        rve rveVar = this.r;
        bd0 bd0Var = new bd0(this, getParentActivity(), ad0Var);
        this.a = bd0Var;
        rveVar.addView(bd0Var);
        TextView textView = new TextView(getParentActivity());
        this.Y = textView;
        textView.setText(md6.M0(2131752062, null));
        TextView textView2 = this.Y;
        int i = eve.s6;
        fwe.X(textView2, i, null);
        this.Y.setTextSize(1, 14.0f);
        this.Y.setGravity(17);
        this.r.addView(this.Y, f2i.t(-1, -2, 0, 21, 10, 21, 10));
        cd0 cd0Var = new cd0(this, getParentActivity());
        gd0 gd0Var = new gd0(this, getParentActivity());
        this.M = gd0Var;
        cd0Var.addView(gd0Var);
        this.r.addView(cd0Var, f2i.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.X = textView3;
        textView3.setText(md6.M0(2131752054, null));
        fwe.X(this.X, i, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, f2i.t(-1, -2, 0, 21, 18, 21, 10));
        dd0 dd0Var = new dd0(this, this, getParentActivity(), getThemedColor(eve.A6));
        this.b = dd0Var;
        dd0Var.V = true;
        dd0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, f2i.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        ad0Var.addView(this.r, f2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        e61 e61Var = new e61(this.resourceProvider, context, true);
        this.y = e61Var;
        e61Var.f();
        this.y.d.r(false, false);
        byte b3 = this.Z.Z;
        if (b3 == 1) {
            this.s = md6.M0(2131745062, null);
        } else if (b3 == 3) {
            this.s = md6.M0(2131745059, null);
        } else if (b3 == 2) {
            this.s = md6.M0(2131745048, null);
        } else if (hp5Var == null || hp5Var.c != 2) {
            this.s = md6.M0(2131745046, null);
        } else {
            this.s = md6.M0(2131743759, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new jm2(R.drawable.msg_mini_lock2, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new j1(this, (byte) 16));
        this.H = new FrameLayout(context);
        ad0Var.addView(this.y, f2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        ad0Var.addView(this.H, f2i.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        ju8 ju8Var = new ju8(this.glassEngine, baseSimpleGlass);
        this.c0 = ju8Var;
        ju8Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.c0.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(ad0Var, this.simpleActionBar, this.resourceProvider);
        sja sjaVar2 = this.simpleActionBar;
        ju8 ju8Var2 = this.c0;
        bn0 bn0Var = ju8Var2.e;
        l25 l25Var = ju8Var2.f;
        sjaVar2.E0 = bn0Var;
        sjaVar2.F0 = l25Var;
        sjaVar2.setBackground(null);
        this.e0 = n3h.m(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.g0);
        baseSimpleGlass.p = new wc0(this, b2);
        C0();
        ad0Var.addView(this.e, f2i.c(-1.0f, -1));
        vb1 vb1Var = new vb1(ad0Var);
        this.N = vb1Var;
        vb1Var.h = new uc0(this, b2);
        ad0Var.setClipToPadding(false);
        this.fragmentView = ad0Var;
        return ad0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (pm.B(r4) > 0.721f) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (pm.B(eve.v0(null, eve.U6, false)) <= 0.721f) goto L24;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isLightStatusBar() {
        bd0 bd0Var = this.a;
        boolean z = true;
        if (bd0Var != null && (bd0Var.w || (bd0Var.x >= 0.0f && bd0Var.h != null))) {
            fd0 fd0Var = bd0Var.h;
            int i = fd0Var.c;
            int i2 = fd0Var.d;
            if (i2 != 0) {
                i = im2.f(0.5f, i, i2);
            }
            int i3 = fd0Var.e;
            if (i3 != 0) {
                i = im2.f(0.5f, i, i3);
            }
            int i4 = fd0Var.f;
            if (i4 != 0) {
                i = im2.f(0.5f, i, i4);
            }
        }
        xc0 xc0Var = this.U;
        if (xc0Var != null) {
            pm.q3(xc0Var, z);
        }
        return z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131746810, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = M0;
            bfVar.V = md6.M0(2131751328, null);
            alertDialog$Builder.j(md6.M0(2131747112, null), new vc0(this, b));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            showDialog(bfVar);
            bfVar.i();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        View view = this.fragmentView;
        if (view != null) {
            view.setPadding(0, 0, 0, Math.max(i4, this.a0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mbg onInsetsInternal(View view, mbg mbgVar) {
        this.a0 = mbgVar.a.f(8).d;
        return super.onInsetsInternal(view, mbgVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), getClassGuid());
    }

    public final void s0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
            this.K = null;
        }
    }

    public final boolean t0() {
        if (yhf.h(this.currentAccount).p()) {
            return false;
        }
        bd0 bd0Var = this.a;
        fd0 fd0Var = bd0Var.h;
        return (fd0Var != null && fd0Var.b) || bd0Var.n;
    }

    public final void u0() {
        int i;
        File file;
        vp6 vp6Var;
        if (this.a.getImageReceiver() == null || !this.a.getImageReceiver().B()) {
            return;
        }
        byte b = 1;
        if (t0()) {
            new d41(this.H, this.resourceProvider).Q(R.raw.star_premium_2, 36, pm.S2(md6.M0(2131746598, null), -1, 2, new uc0(this, b), null)).j();
            return;
        }
        j11 j11Var = this.L;
        if (j11Var != null) {
            bd0 bd0Var = this.a;
            fd0 fd0Var = bd0Var.h;
            long j = bd0Var.a;
            dsb dsbVar = bd0Var.b;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) j11Var.b;
            kd0 kd0Var = (kd0) j11Var.c;
            boolean z = ChatAttachAlertPhotoLayout.T1;
            f12 f12Var = chatAttachAlertPhotoLayout.d;
            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
            hashMap.clear();
            Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            k45 k45Var = new k45();
            if (fd0Var != null) {
                i = 0;
                k45Var.d(fd0Var.c, fd0Var.d, fd0Var.e, fd0Var.f);
            } else {
                i = 0;
                int[] iArr = i0[0];
                k45Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            k45Var.b(0.0f, 0.0f, 800.0f, 800.0f);
            canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, k45Var.c);
            File B = sc4.B(4);
            StringBuilder sb = new StringBuilder();
            byte b2 = 4;
            sb.append(yda.p());
            sb.append("avatar_background.png");
            File file2 = new File(B, sb.toString());
            try {
                file2.createNewFile();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(byteArray);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            ImageReceiver imageReceiver = bd0Var.getImageReceiver();
            if (imageReceiver.l() != null) {
                Bitmap p = imageReceiver.l().p();
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.d0(p);
                imageReceiver2.g0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver2.o0(72);
                imageReceiver2.g(canvas);
                imageReceiver2.f();
                p.recycle();
                file = file2;
            } else {
                if (imageReceiver.x() != null) {
                    file = file2;
                    imageReceiver.x().J(0, false, true);
                } else {
                    file = file2;
                }
                imageReceiver.g0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver.o0(72);
                imageReceiver.g(canvas);
            }
            File file3 = new File(sc4.B(4), yda.p() + "avatar_background.png");
            try {
                file3.createNewFile();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                fileOutputStream2.write(byteArray2);
                fileOutputStream2.flush();
                fileOutputStream2.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            if (bd0Var.getImageReceiver().l() == null && bd0Var.getImageReceiver().x() == null) {
                vp6Var = new vp6(0, file3.getPath(), 0, false, 0, 0);
            } else {
                vp6Var = new vp6(0, file.getPath(), 0, false, 0, 0);
                vp6Var.c = file3.getPath();
                if (bd0Var.a != 0) {
                    jbd jbdVar = new jbd();
                    jbdVar.emoji_id = bd0Var.a;
                    jbdVar.background_colors.add(Integer.valueOf(bd0Var.h.c));
                    int i2 = bd0Var.h.d;
                    if (i2 != 0) {
                        jbdVar.background_colors.add(Integer.valueOf(i2));
                    }
                    int i3 = bd0Var.h.e;
                    if (i3 != 0) {
                        jbdVar.background_colors.add(Integer.valueOf(i3));
                    }
                    int i4 = bd0Var.h.f;
                    if (i4 != 0) {
                        jbdVar.background_colors.add(Integer.valueOf(i4));
                    }
                    vp6Var.S = jbdVar;
                } else if (bd0Var.b != null) {
                    kbd kbdVar = new kbd();
                    dsb dsbVar2 = bd0Var.b;
                    kbdVar.sticker_id = dsbVar2.id;
                    kbdVar.stickerset = n57.n1(dsbVar2);
                    kbdVar.background_colors.add(Integer.valueOf(bd0Var.h.c));
                    int i5 = bd0Var.h.d;
                    if (i5 != 0) {
                        kbdVar.background_colors.add(Integer.valueOf(i5));
                    }
                    int i6 = bd0Var.h.e;
                    if (i6 != 0) {
                        kbdVar.background_colors.add(Integer.valueOf(i6));
                    }
                    int i7 = bd0Var.h.f;
                    if (i7 != 0) {
                        kbdVar.background_colors.add(Integer.valueOf(i7));
                    }
                    vp6Var.S = kbdVar;
                }
                bmf bmfVar = new bmf();
                vp6Var.s = bmfVar;
                bmfVar.o = file.getPath();
                bmf bmfVar2 = vp6Var.s;
                bmfVar2.k = 800;
                bmfVar2.l = 800;
                bmfVar2.h = 800;
                bmfVar2.i = 800;
                bmfVar2.J = true;
                bmfVar2.m = -1;
                bmfVar2.u = true;
                bmfVar2.a = 0L;
                bmfVar2.d = 0.0f;
                bmfVar2.b = bd0Var.getDuration();
                bmf bmfVar3 = vp6Var.s;
                bmfVar3.n = 30;
                bmfVar3.c = 0L;
                long j2 = bmfVar3.b;
                bmfVar3.q = (int) ((j2 / 1000.0f) * 115200.0f);
                bmfVar3.r = j2;
                zlf zlfVar = new zlf();
                zlfVar.a = (byte) 0;
                if (dsbVar == null) {
                    dsbVar = en.e(yhf.w0, j);
                }
                if (dsbVar != null) {
                    zlfVar.q = 560;
                    zlfVar.r = 560;
                    zlfVar.f = 0.7f;
                    zlfVar.g = 0.7f;
                    zlfVar.c = 0.15f;
                    zlfVar.d = 0.15f;
                    zlfVar.B = dsbVar;
                    zlfVar.C = null;
                    sc4.I(yhf.w0);
                    zlfVar.j = sc4.M(dsbVar, null, true, true).getAbsolutePath();
                    zlfVar.s = 0.13f;
                    if (n57.W2(dsbVar, true) || n57.c5(dsbVar)) {
                        boolean W2 = n57.W2(dsbVar, true);
                        byte b3 = zlfVar.b;
                        if (W2) {
                            b2 = 1;
                        }
                        zlfVar.b = (byte) (b3 | b2);
                    }
                    if (n57.P4(dsbVar)) {
                        zlfVar.l = -1;
                        zlfVar.b = (byte) (zlfVar.b | 8);
                    }
                    vp6Var.s.H = new ArrayList();
                    vp6Var.s.H.add(zlfVar);
                }
            }
            hashMap.put(-1, vp6Var);
            ChatAttachAlertPhotoLayout.W1.add(-1);
            f12Var.g3.T1(7, true, false, 0, 0, 0L, f12Var.w0(), false, 0L);
            if (!kd0Var.T) {
                e eVar = f12Var.n1;
                if (eVar != null) {
                    eVar.removeSelfFromStack();
                }
                kd0Var.finishFragment();
            }
        }
        if (this.T) {
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, boolean z2, boolean z3) {
        if (this.W) {
            return;
        }
        s0();
        byte b = 2;
        byte b2 = 1;
        this.K = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
        if (z2) {
            this.a.x = this.I;
            jq7.e().k(jq7.A4, new Object[0]);
        }
        this.K.addUpdateListener(new y30(this, z2, b2));
        this.K.addListener(new z5(this, z, z2, b));
        ValueAnimator valueAnimator = this.K;
        if (z3) {
            valueAnimator.setInterpolator(q33.h);
            this.K.setDuration(350L);
            this.K.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(q33.f);
            this.K.setDuration(250L);
        }
        this.K.start();
    }

    public final void w0(boolean z, long j, dsb dsbVar) {
        bd0 bd0Var = this.a;
        bd0Var.a = j;
        bd0Var.b = dsbVar;
        id0 id0Var = bd0Var.c;
        if (j == 0) {
            id0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().X(vo5.b(dsbVar), "100_100", null, null, iuh.e(dsbVar, eve.g6, 0.2f, null), 0L, "tgs", dsbVar, 0);
        } else {
            id0Var.setAnimatedEmojiDrawable(new en(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().l() != null) {
            this.a.getImageReceiver().l().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().x() != null) {
            this.a.getImageReceiver().x().J(0, false, true);
        }
        this.n = true;
        B0();
    }

    public final void x0(boolean z, float f) {
        this.I = f;
        float f2 = ((this.d - this.c) - pm.m) * f;
        if (this.Q == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            this.a.setExpanded(f > 0.5f);
        }
    }

    public final void y0(long j) {
        bd0 bd0Var = this.a;
        if (bd0Var == null) {
            return;
        }
        fd0 fd0Var = new fd0();
        int[] iArr = i0[0];
        fd0Var.c = iArr[0];
        fd0Var.d = iArr[1];
        fd0Var.e = iArr[2];
        fd0Var.f = iArr[3];
        bd0Var.b(fd0Var, false);
        B0();
        bd0 bd0Var2 = this.a;
        bd0Var2.a = j;
        bd0Var2.c.setAnimatedEmojiDrawable(new en(14, this.currentAccount, j));
        this.M.I1(fd0Var);
        this.b.setForUser(false);
    }

    public final void z0(ld0 ld0Var) {
        fd0 backgroundGradient = ld0Var.getBackgroundGradient();
        bd0 bd0Var = this.a;
        if (bd0Var == null) {
            return;
        }
        bd0Var.b(backgroundGradient, false);
        B0();
        if (ld0Var.getAnimatedEmoji() != null) {
            long h = ld0Var.getAnimatedEmoji().h();
            bd0 bd0Var2 = this.a;
            bd0Var2.a = h;
            bd0Var2.c.setAnimatedEmojiDrawable(new en(14, this.currentAccount, h));
        }
        this.M.I1(backgroundGradient);
        this.b.setForUser(false);
    }
}
