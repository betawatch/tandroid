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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rc0 extends e {
    public static final int[][] d0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] e0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public a I;
    public l11 J;
    public nc0 K;
    public fc1 L;
    public boolean M;
    public ValueAnimator N;
    public float O;
    public final Paint P;
    public int Q;
    public boolean R;
    public t7 S;
    public dc0 T;
    public final gs5 U;
    public boolean V;
    public TextView W;
    public TextView X;
    public final is5 Y;
    public mc0 Z;
    public ic0 a;
    public boolean a0;
    public kc0 b;
    public float b0;
    public int c;
    public ValueAnimator c0;
    public int d;
    public View e;
    public boolean f;
    public boolean h;
    public boolean n;
    public gwb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public g61 y;

    public rc0(is5 is5Var, gs5 gs5Var) {
        super(null);
        this.P = new Paint();
        this.R = true;
        this.a0 = false;
        this.b0 = 0.0f;
        this.Y = is5Var;
        this.U = gs5Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.hasOwnBackground = true;
        this.actionBar.setBackgroundDrawable(null);
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(true);
        a aVar = this.actionBar;
        int i = svb.G6;
        qwb.l(aVar, 5, i, null);
        qwb.l(this.actionBar, 1, i, null);
        qwb.l(this.actionBar, 3, svb.i6, null);
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(fg6.M0(2131746955, null));
        this.actionBar.setActionBarMenuOnItemClick(new gc0(this, (byte) 0));
        this.actionBar.getTitleTextView().setAlpha(0.0f);
        a aVar2 = new a(getParentActivity(), null);
        this.I = aVar2;
        aVar2.setCastShadows(false);
        this.I.setAddToContainer(false);
        this.I.setOccupyStatusBar(true);
        this.I.setClipChildren(false);
        int o = qo2.o(-1, 60);
        this.I.L(-1, false);
        this.I.setBackButtonDrawable(new je0(false));
        this.I.setAllowOverlayTitle(false);
        this.I.K(o, false);
        s6 x = this.I.x();
        x.setClipChildren(false);
        byte b2 = 2;
        gs5 gs5Var = this.U;
        t7 e = x.e(1, (gs5Var == null || gs5Var.c != 2) ? fg6.M0(2131745192, null) : fg6.M0(2131744003, null));
        this.S = e;
        e.setBackground(svb.f0(o, 3, -1));
        this.I.setActionBarMenuOnItemClick(new gc0(this, (byte) 1));
        this.r = new gwb(b2, getParentActivity(), this);
        hc0 hc0Var = new hc0(this, context);
        hc0Var.setFitsSystemWindows(true);
        qwb.h(svb.a7, null, hc0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, ul.m, 0, 0);
        this.r.setOrientation(1);
        gwb gwbVar = this.r;
        ic0 ic0Var = new ic0(this, getParentActivity(), hc0Var);
        this.a = ic0Var;
        gwbVar.addView(ic0Var);
        TextView textView = new TextView(getParentActivity());
        this.X = textView;
        textView.setText(fg6.M0(2131752097, null));
        TextView textView2 = this.X;
        int i2 = svb.y6;
        qwb.X(textView2, i2, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, n0f.t(-1, -2, 0, 21, 10, 21, 10));
        jc0 jc0Var = new jc0(this, getParentActivity());
        nc0 nc0Var = new nc0(this, getParentActivity());
        this.K = nc0Var;
        jc0Var.addView(nc0Var);
        this.r.addView(jc0Var, n0f.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.W = textView3;
        textView3.setText(fg6.M0(2131752089, null));
        qwb.X(this.W, i2, null);
        this.W.setTextSize(1, 14.0f);
        this.W.setGravity(17);
        this.r.addView(this.W, n0f.t(-1, -2, 0, 21, 18, 21, 10));
        kc0 kc0Var = new kc0(this, this, getParentActivity(), getThemedColor(i));
        this.b = kc0Var;
        kc0Var.S = true;
        kc0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, n0f.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        hc0Var.addView(this.r, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        g61 g61Var = new g61(this.resourceProvider, context, true);
        this.y = g61Var;
        g61Var.f();
        this.y.d.r(false, false);
        byte b3 = this.Y.W;
        if (b3 == 1) {
            this.s = fg6.M0(2131745212, null);
        } else if (b3 == 3) {
            this.s = fg6.M0(2131745209, null);
        } else if (b3 == 2) {
            this.s = fg6.M0(2131745198, null);
        } else if (gs5Var == null || gs5Var.c != 2) {
            this.s = fg6.M0(2131745196, null);
        } else {
            this.s = fg6.M0(2131744003, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new ro2(R.drawable.msg_mini_lock2, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 14));
        this.E = new FrameLayout(context);
        hc0Var.addView(this.y, n0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        hc0Var.addView(this.E, n0f.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        hc0Var.addView(this.actionBar);
        hc0Var.addView(this.I);
        hc0Var.addView(this.e, n0f.c(-1.0f, -1));
        fc1 fc1Var = new fc1(hc0Var);
        this.L = fc1Var;
        fc1Var.h = new bc0(this, b);
        this.fragmentView = hc0Var;
        return hc0Var;
    }

    public final void h0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final void i0() {
        if (getParentActivity() == null) {
            return;
        }
        if (!this.n) {
            finishFragment();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(2131746953, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = M0;
        wdVar.S = fg6.M0(2131751363, null);
        alertDialog$Builder.j(fg6.M0(2131747255, null), new cc0(this, (byte) 1));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(wdVar);
        wdVar.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (ul.B(r5) > 0.721f) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x004e, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x004c, code lost:
    
        if (ul.B(svb.x0(null, svb.a7, false)) > 0.721f) goto L24;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isLightStatusBar() {
        boolean z;
        ic0 ic0Var = this.a;
        if (ic0Var != null && (ic0Var.w || (ic0Var.x >= 0.0f && ic0Var.h != null))) {
            mc0 mc0Var = ic0Var.h;
            int i = mc0Var.c;
            int i2 = mc0Var.d;
            if (i2 != 0) {
                i = qo2.f(0.5f, i, i2);
            }
            int i3 = mc0Var.e;
            if (i3 != 0) {
                i = qo2.f(0.5f, i, i3);
            }
            int i4 = mc0Var.f;
            if (i4 != 0) {
                i = qo2.f(0.5f, i, i4);
            }
        }
        if (this.a0 != z) {
            this.a0 = z;
            if (this.actionBar.getAlpha() == 0.0f) {
                o0(z ? 0.0f : 1.0f);
            } else {
                ValueAnimator valueAnimator = this.c0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.c0.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 0.0f : 1.0f);
                this.c0 = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 11));
                this.c0.setDuration(150L).start();
            }
        }
        dc0 dc0Var = this.T;
        if (dc0Var != null) {
            ul.n3(dc0Var, z);
        }
        return z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final boolean j0() {
        if (uic.h(this.currentAccount).p()) {
            return false;
        }
        ic0 ic0Var = this.a;
        mc0 mc0Var = ic0Var.h;
        return (mc0Var != null && mc0Var.b) || ic0Var.n;
    }

    public final void k0() {
        int i;
        File file;
        ct6 ct6Var;
        if (this.a.getImageReceiver() == null || !this.a.getImageReceiver().C()) {
            return;
        }
        byte b = 1;
        if (j0()) {
            new h41(this.E, this.resourceProvider).Q(R.raw.star_premium_2, 36, ul.P2(fg6.M0(2131746742, null), -1, 2, new bc0(this, b), null)).j();
            return;
        }
        l11 l11Var = this.J;
        if (l11Var != null) {
            ic0 ic0Var = this.a;
            mc0 mc0Var = ic0Var.h;
            long j = ic0Var.a;
            TLRPC.Document document = ic0Var.b;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) l11Var.b;
            rc0 rc0Var = (rc0) l11Var.c;
            boolean z = ChatAttachAlertPhotoLayout.J1;
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
            hashMap.clear();
            Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            n55 n55Var = new n55();
            if (mc0Var != null) {
                i = 0;
                n55Var.d(mc0Var.c, mc0Var.d, mc0Var.e, mc0Var.f);
            } else {
                i = 0;
                int[] iArr = d0[0];
                n55Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            n55Var.b(0.0f, 0.0f, 800.0f, 800.0f);
            canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, n55Var.c);
            File A = df4.A(4);
            StringBuilder sb = new StringBuilder();
            byte b2 = 4;
            sb.append(fma.p());
            sb.append("avatar_background.png");
            File file2 = new File(A, sb.toString());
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
            ImageReceiver imageReceiver = ic0Var.getImageReceiver();
            if (imageReceiver.m() != null) {
                Bitmap p = imageReceiver.m().p();
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.f0(p);
                imageReceiver2.i0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver2.q0(72);
                imageReceiver2.h(canvas, null);
                imageReceiver2.f();
                p.recycle();
                file = file2;
            } else {
                if (imageReceiver.y() != null) {
                    file = file2;
                    imageReceiver.y().J(0, false, true);
                } else {
                    file = file2;
                }
                imageReceiver.i0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver.q0(72);
                imageReceiver.h(canvas, null);
            }
            File file3 = new File(df4.A(4), fma.p() + "avatar_background.png");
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
            if (ic0Var.getImageReceiver().m() == null && ic0Var.getImageReceiver().y() == null) {
                ct6Var = new ct6(0, file3.getPath(), 0, false, 0, 0);
            } else {
                ct6Var = new ct6(0, file.getPath(), 0, false, 0, 0);
                ct6Var.c = file3.getPath();
                if (ic0Var.a != 0) {
                    TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                    tL_videoSizeEmojiMarkup.emoji_id = ic0Var.a;
                    tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(ic0Var.h.c));
                    int i2 = ic0Var.h.d;
                    if (i2 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                    }
                    int i3 = ic0Var.h.e;
                    if (i3 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                    }
                    int i4 = ic0Var.h.f;
                    if (i4 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                    }
                    ct6Var.S = tL_videoSizeEmojiMarkup;
                } else if (ic0Var.b != null) {
                    TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                    TLRPC.Document document2 = ic0Var.b;
                    tL_videoSizeStickerMarkup.sticker_id = document2.id;
                    tL_videoSizeStickerMarkup.stickerset = k97.j1(document2);
                    tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(ic0Var.h.c));
                    int i5 = ic0Var.h.d;
                    if (i5 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                    }
                    int i6 = ic0Var.h.e;
                    if (i6 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                    }
                    int i7 = ic0Var.h.f;
                    if (i7 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                    }
                    ct6Var.S = tL_videoSizeStickerMarkup;
                }
                lmc lmcVar = new lmc();
                ct6Var.s = lmcVar;
                lmcVar.o = file.getPath();
                lmc lmcVar2 = ct6Var.s;
                lmcVar2.k = 800;
                lmcVar2.l = 800;
                lmcVar2.h = 800;
                lmcVar2.i = 800;
                lmcVar2.I = true;
                lmcVar2.m = -1;
                lmcVar2.t = true;
                lmcVar2.a = 0L;
                lmcVar2.d = 0.0f;
                lmcVar2.b = ic0Var.getDuration();
                lmc lmcVar3 = ct6Var.s;
                lmcVar3.n = 30;
                lmcVar3.c = 0L;
                long j2 = lmcVar3.b;
                lmcVar3.q = (int) ((j2 / 1000.0f) * 115200.0f);
                lmcVar3.r = j2;
                jmc jmcVar = new jmc();
                jmcVar.a = (byte) 0;
                if (document == null) {
                    document = jm.e(uic.t0, j);
                }
                if (document != null) {
                    jmcVar.q = 560;
                    jmcVar.r = 560;
                    jmcVar.f = 0.7f;
                    jmcVar.g = 0.7f;
                    jmcVar.c = 0.15f;
                    jmcVar.d = 0.15f;
                    jmcVar.B = document;
                    jmcVar.C = null;
                    df4.H(uic.t0);
                    jmcVar.j = df4.L(document, null, true, true).getAbsolutePath();
                    jmcVar.s = 0.13f;
                    if (k97.L2(document, true) || k97.O4(document)) {
                        boolean L2 = k97.L2(document, true);
                        byte b3 = jmcVar.b;
                        if (L2) {
                            b2 = 1;
                        }
                        jmcVar.b = (byte) (b3 | b2);
                    }
                    if (k97.C4(document)) {
                        jmcVar.l = -1;
                        jmcVar.b = (byte) (jmcVar.b | 8);
                    }
                    ct6Var.s.G = new ArrayList();
                    ct6Var.s.G.add(jmcVar);
                }
            }
            hashMap.put(-1, ct6Var);
            ChatAttachAlertPhotoLayout.M1.add(-1);
            b32Var.d3.C0(7, true, false, 0, 0, 0L, b32Var.w0(), false, 0L);
            if (!rc0Var.R) {
                e eVar = b32Var.k1;
                if (eVar != null) {
                    eVar.removeSelfFromStack();
                }
                rc0Var.finishFragment();
            }
        }
        if (this.R) {
            finishFragment();
        }
    }

    public final void l0(boolean z, boolean z2, boolean z3) {
        if (this.V) {
            return;
        }
        h0();
        byte b = 2;
        byte b2 = 1;
        this.H = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        if (z2) {
            this.a.x = this.F;
            yt7.e().k(yt7.w4, new Object[0]);
        }
        this.H.addUpdateListener(new g30(b2, this, z2));
        this.H.addListener(new y5(this, z, z2, b));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(n63.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(n63.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    public final void m0(boolean z, long j, TLRPC.Document document) {
        ic0 ic0Var = this.a;
        ic0Var.a = j;
        ic0Var.b = document;
        pc0 pc0Var = ic0Var.c;
        if (j == 0) {
            pc0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(sr5.b(document), "100_100", null, null, sr3.f(document, svb.m6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            pc0Var.setAnimatedEmojiDrawable(new jm(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().J(0, false, true);
        }
        this.n = true;
        s0();
    }

    public final void n0(boolean z, float f) {
        this.F = f;
        float f2 = ((this.d - this.c) - ul.m) * f;
        if (this.O == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            this.a.setExpanded(f > 0.5f);
        }
    }

    public final void o0(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            int f2 = qo2.f(f, -16777216, -1);
            int o = qo2.o(f2, 60);
            this.I.L(f2, false);
            this.S.setBackground(svb.f0(o, 3, -1));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131746953, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.U = M0;
            wdVar.S = fg6.M0(2131751363, null);
            alertDialog$Builder.j(fg6.M0(2131747255, null), new cc0(this, b));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            showDialog(wdVar);
            wdVar.k();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ul.X2(getParentActivity(), getClassGuid());
    }

    public final void p0(long j) {
        ic0 ic0Var = this.a;
        if (ic0Var == null) {
            return;
        }
        mc0 mc0Var = new mc0();
        int[] iArr = d0[0];
        mc0Var.c = iArr[0];
        mc0Var.d = iArr[1];
        mc0Var.e = iArr[2];
        mc0Var.f = iArr[3];
        ic0Var.b(mc0Var, false);
        s0();
        ic0 ic0Var2 = this.a;
        ic0Var2.a = j;
        ic0Var2.c.setAnimatedEmojiDrawable(new jm(14, this.currentAccount, j));
        this.K.G1(mc0Var);
        this.b.setForUser(false);
    }

    public final void q0(tc0 tc0Var) {
        mc0 backgroundGradient = tc0Var.getBackgroundGradient();
        ic0 ic0Var = this.a;
        if (ic0Var == null) {
            return;
        }
        ic0Var.b(backgroundGradient, false);
        s0();
        if (tc0Var.getAnimatedEmoji() != null) {
            long h = tc0Var.getAnimatedEmoji().h();
            ic0 ic0Var2 = this.a;
            ic0Var2.a = h;
            ic0Var2.c.setAnimatedEmojiDrawable(new jm(14, this.currentAccount, h));
        }
        this.K.G1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void r0(TLRPC.VideoSize videoSize) {
        mc0 mc0Var = new mc0();
        mc0Var.c = qo2.o(videoSize.background_colors.get(0).intValue(), yt7.d4);
        mc0Var.d = videoSize.background_colors.size() > 1 ? qo2.o(videoSize.background_colors.get(1).intValue(), yt7.d4) : 0;
        mc0Var.e = videoSize.background_colors.size() > 2 ? qo2.o(videoSize.background_colors.get(2).intValue(), yt7.d4) : 0;
        mc0Var.f = videoSize.background_colors.size() > 3 ? qo2.o(videoSize.background_colors.get(3).intValue(), yt7.d4) : 0;
        this.a.b(mc0Var, false);
        s0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            m0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = yw6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i = 0; i < n0.documents.size(); i++) {
                    if (n0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i);
                    }
                }
            }
            m0(false, 0L, document);
        }
        this.K.G1(mc0Var);
        this.b.setForUser(true);
    }

    public final void s0() {
        boolean j0 = j0();
        if (this.x != j0) {
            g61 g61Var = this.y;
            this.x = j0;
            g61Var.i(j0 ? this.w : this.s, true, true);
        }
    }
}
