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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ge0 extends e {
    public static final int[][] i0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] j0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public z21 L;
    public ce0 M;
    public wd1 N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public final Paint R;
    public int S;
    public boolean T;
    public td0 U;
    public final a06 V;
    public boolean W;
    public TextView X;
    public TextView Y;
    public final c06 Z;
    public xd0 a;
    public int a0;
    public zd0 b;
    public final Paint b0;
    public int c;
    public y89 c0;
    public int d;
    public r3b d0;
    public View e;
    public jo0 e0;
    public boolean f;
    public float f0;
    public final jb5 g0;
    public boolean h;
    public be0 h0;
    public boolean n;
    public tqd r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public y71 y;

    public ge0(c06 c06Var, a06 a06Var) {
        super(null);
        this.R = new Paint();
        this.T = true;
        this.b0 = new Paint();
        this.f0 = -1.0f;
        this.g0 = new jb5(this);
        this.Z = c06Var;
        this.V = a06Var;
    }

    public final void A0(TLRPC.VideoSize videoSize) {
        be0 be0Var = new be0();
        be0Var.c = fr2.p(videoSize.background_colors.get(0).intValue(), q28.d4);
        be0Var.d = videoSize.background_colors.size() > 1 ? fr2.p(videoSize.background_colors.get(1).intValue(), q28.d4) : 0;
        be0Var.e = videoSize.background_colors.size() > 2 ? fr2.p(videoSize.background_colors.get(2).intValue(), q28.d4) : 0;
        be0Var.f = videoSize.background_colors.size() > 3 ? fr2.p(videoSize.background_colors.get(3).intValue(), q28.d4) : 0;
        this.a.b(be0Var, false);
        B0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            w0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet o0 = c57.e0(this.currentAccount).o0(tL_videoSizeStickerMarkup.stickerset, false);
            if (o0 != null) {
                for (int i = 0; i < o0.documents.size(); i++) {
                    if (o0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = o0.documents.get(i);
                    }
                }
            }
            w0(false, 0L, document);
        }
        this.M.I1(be0Var);
        this.b.setForUser(true);
    }

    public final void B0() {
        boolean t0 = t0();
        if (this.x != t0) {
            y71 y71Var = this.y;
            this.x = t0;
            y71Var.i(t0 ? this.w : this.s, true, true);
        }
    }

    public final void C0() {
        xd0 xd0Var;
        y89 y89Var = this.c0;
        if (y89Var == null || (xd0Var = this.a) == null) {
            return;
        }
        float f = this.W ? 0.0f : xd0Var.s.c * (1.0f - this.Q);
        float f2 = 1.0f - f;
        if (this.f0 != f2) {
            this.f0 = f2;
            if (y89Var.m != f2) {
                y89Var.m = f2;
                y89Var.b();
            }
            this.simpleActionBar.d0(fr2.f(f, getThemedColor(fqd.A6), -1), false);
            this.simpleActionBar.i0();
        }
        this.d0.c(f > 0.5f, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131746845, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        o3b o3bVar = this.simpleActionBar;
        byte b = 2;
        a06 a06Var = this.V;
        r3b D = o3bVar.D(1, (a06Var == null || a06Var.c != 2) ? oo6.M0(2131745075, null) : oo6.M0(2131743857, null), null, null);
        this.d0 = D;
        byte b2 = 0;
        D.a(true, false);
        this.d0.c(false, false);
        this.r = new tqd(b, getParentActivity(), this);
        wd0 wd0Var = new wd0(this, context);
        hrd.h(fqd.U6, null, wd0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, an.m, 0, 0);
        this.r.setOrientation(1);
        tqd tqdVar = this.r;
        xd0 xd0Var = new xd0(this, getParentActivity(), wd0Var);
        this.a = xd0Var;
        tqdVar.addView(xd0Var);
        TextView textView = new TextView(getParentActivity());
        this.Y = textView;
        textView.setText(oo6.M0(2131752062, null));
        TextView textView2 = this.Y;
        int i = fqd.s6;
        hrd.X(textView2, i, null);
        this.Y.setTextSize(1, 14.0f);
        this.Y.setGravity(17);
        this.r.addView(this.Y, hyg.t(-1, -2, 0, 21, 10, 21, 10));
        yd0 yd0Var = new yd0(this, getParentActivity());
        ce0 ce0Var = new ce0(this, getParentActivity());
        this.M = ce0Var;
        yd0Var.addView(ce0Var);
        this.r.addView(yd0Var, hyg.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.X = textView3;
        textView3.setText(oo6.M0(2131752054, null));
        hrd.X(this.X, i, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, hyg.t(-1, -2, 0, 21, 18, 21, 10));
        zd0 zd0Var = new zd0(this, this, getParentActivity(), getThemedColor(fqd.A6));
        this.b = zd0Var;
        zd0Var.V = true;
        zd0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, hyg.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        wd0Var.addView(this.r, hyg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        y71 y71Var = new y71(this.resourceProvider, context, true);
        this.y = y71Var;
        y71Var.f();
        this.y.d.r(false, false);
        byte b3 = this.Z.Z;
        if (b3 == 1) {
            this.s = oo6.M0(2131745095, null);
        } else if (b3 == 3) {
            this.s = oo6.M0(2131745092, null);
        } else if (b3 == 2) {
            this.s = oo6.M0(2131745081, null);
        } else if (a06Var == null || a06Var.c != 2) {
            this.s = oo6.M0(2131745079, null);
        } else {
            this.s = oo6.M0(2131743857, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new gr2(R.drawable.msg_mini_lock2, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new j1(this, (byte) 16));
        this.H = new FrameLayout(context);
        wd0Var.addView(this.y, hyg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        wd0Var.addView(this.H, hyg.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        y89 y89Var = new y89(this.glassEngine, baseSimpleGlass);
        this.c0 = y89Var;
        y89Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.c0.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(wd0Var, this.simpleActionBar, this.resourceProvider);
        o3b o3bVar2 = this.simpleActionBar;
        y89 y89Var2 = this.c0;
        go0 go0Var = y89Var2.e;
        bb5 bb5Var = y89Var2.f;
        o3bVar2.E0 = go0Var;
        o3bVar2.F0 = bb5Var;
        o3bVar2.setBackground(null);
        this.e0 = d0g.m(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.g0);
        baseSimpleGlass.p = new sd0(this, b2);
        C0();
        wd0Var.addView(this.e, hyg.c(-1.0f, -1));
        wd1 wd1Var = new wd1(wd0Var);
        this.N = wd1Var;
        wd1Var.h = new qd0(this, b2);
        wd0Var.setClipToPadding(false);
        this.fragmentView = wd0Var;
        return wd0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (an.B(r4) > 0.721f) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (an.B(fqd.v0(null, fqd.U6, false)) <= 0.721f) goto L24;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isLightStatusBar() {
        xd0 xd0Var = this.a;
        boolean z = true;
        if (xd0Var != null && (xd0Var.w || (xd0Var.x >= 0.0f && xd0Var.h != null))) {
            be0 be0Var = xd0Var.h;
            int i = be0Var.c;
            int i2 = be0Var.d;
            if (i2 != 0) {
                i = fr2.f(0.5f, i, i2);
            }
            int i3 = be0Var.e;
            if (i3 != 0) {
                i = fr2.f(0.5f, i, i3);
            }
            int i4 = be0Var.f;
            if (i4 != 0) {
                i = fr2.f(0.5f, i, i4);
            }
        }
        td0 td0Var = this.U;
        if (td0Var != null) {
            an.q3(td0Var, z);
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
            String M0 = oo6.M0(2131746843, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.X = M0;
            dfVar.V = oo6.M0(2131751328, null);
            alertDialog$Builder.j(oo6.M0(2131747145, null), new rd0(this, b));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            showDialog(dfVar);
            dfVar.i();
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
    public final h8f onInsetsInternal(View view, h8f h8fVar) {
        this.a0 = h8fVar.a.f(8).d;
        return super.onInsetsInternal(view, h8fVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), getClassGuid());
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
        if (aee.h(this.currentAccount).p()) {
            return false;
        }
        xd0 xd0Var = this.a;
        be0 be0Var = xd0Var.h;
        return (be0Var != null && be0Var.b) || xd0Var.n;
    }

    public final void u0() {
        int i;
        File file;
        f17 f17Var;
        if (this.a.getImageReceiver() == null || !this.a.getImageReceiver().B()) {
            return;
        }
        byte b = 1;
        if (t0()) {
            new w51(this.H, this.resourceProvider).Q(R.raw.star_premium_2, 36, an.S2(oo6.M0(2131746631, null), -1, 2, new qd0(this, b), null)).j();
            return;
        }
        z21 z21Var = this.L;
        if (z21Var != null) {
            xd0 xd0Var = this.a;
            be0 be0Var = xd0Var.h;
            long j = xd0Var.a;
            TLRPC.Document document = xd0Var.b;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) z21Var.b;
            ge0 ge0Var = (ge0) z21Var.c;
            boolean z = ChatAttachAlertPhotoLayout.T1;
            s42 s42Var = chatAttachAlertPhotoLayout.d;
            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
            hashMap.clear();
            Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            cd5 cd5Var = new cd5();
            if (be0Var != null) {
                i = 0;
                cd5Var.d(be0Var.c, be0Var.d, be0Var.e, be0Var.f);
            } else {
                i = 0;
                int[] iArr = i0[0];
                cd5Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            cd5Var.b(0.0f, 0.0f, 800.0f, 800.0f);
            canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, cd5Var.c);
            File B = gk4.B(4);
            StringBuilder sb = new StringBuilder();
            byte b2 = 4;
            sb.append(pwa.p());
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
            ImageReceiver imageReceiver = xd0Var.getImageReceiver();
            if (imageReceiver.l() != null) {
                Bitmap p = imageReceiver.l().p();
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                imageReceiver2.e0(p);
                imageReceiver2.h0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver2.p0(72);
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
                imageReceiver.h0(120.0f, 120.0f, 560.0f, 560.0f);
                imageReceiver.p0(72);
                imageReceiver.g(canvas);
            }
            File file3 = new File(gk4.B(4), pwa.p() + "avatar_background.png");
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
            if (xd0Var.getImageReceiver().l() == null && xd0Var.getImageReceiver().x() == null) {
                f17Var = new f17(0, file3.getPath(), 0, false, 0, 0);
            } else {
                f17Var = new f17(0, file.getPath(), 0, false, 0, 0);
                f17Var.c = file3.getPath();
                if (xd0Var.a != 0) {
                    TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                    tL_videoSizeEmojiMarkup.emoji_id = xd0Var.a;
                    tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(xd0Var.h.c));
                    int i2 = xd0Var.h.d;
                    if (i2 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                    }
                    int i3 = xd0Var.h.e;
                    if (i3 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                    }
                    int i4 = xd0Var.h.f;
                    if (i4 != 0) {
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                    }
                    f17Var.S = tL_videoSizeEmojiMarkup;
                } else if (xd0Var.b != null) {
                    TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                    TLRPC.Document document2 = xd0Var.b;
                    tL_videoSizeStickerMarkup.sticker_id = document2.id;
                    tL_videoSizeStickerMarkup.stickerset = hh7.m1(document2);
                    tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(xd0Var.h.c));
                    int i5 = xd0Var.h.d;
                    if (i5 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                    }
                    int i6 = xd0Var.h.e;
                    if (i6 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                    }
                    int i7 = xd0Var.h.f;
                    if (i7 != 0) {
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                    }
                    f17Var.S = tL_videoSizeStickerMarkup;
                }
                die dieVar = new die();
                f17Var.s = dieVar;
                dieVar.o = file.getPath();
                die dieVar2 = f17Var.s;
                dieVar2.k = 800;
                dieVar2.l = 800;
                dieVar2.h = 800;
                dieVar2.i = 800;
                dieVar2.J = true;
                dieVar2.m = -1;
                dieVar2.u = true;
                dieVar2.a = 0L;
                dieVar2.d = 0.0f;
                dieVar2.b = xd0Var.getDuration();
                die dieVar3 = f17Var.s;
                dieVar3.n = 30;
                dieVar3.c = 0L;
                long j2 = dieVar3.b;
                dieVar3.q = (int) ((j2 / 1000.0f) * 115200.0f);
                dieVar3.r = j2;
                bie bieVar = new bie();
                bieVar.a = (byte) 0;
                if (document == null) {
                    document = pn.e(aee.w0, j);
                }
                if (document != null) {
                    bieVar.q = 560;
                    bieVar.r = 560;
                    bieVar.f = 0.7f;
                    bieVar.g = 0.7f;
                    bieVar.c = 0.15f;
                    bieVar.d = 0.15f;
                    bieVar.B = document;
                    bieVar.C = null;
                    gk4.I(aee.w0);
                    bieVar.j = gk4.M(document, null, true, true).getAbsolutePath();
                    bieVar.s = 0.13f;
                    if (hh7.U2(document, true) || hh7.a5(document)) {
                        boolean U2 = hh7.U2(document, true);
                        byte b3 = bieVar.b;
                        if (U2) {
                            b2 = 1;
                        }
                        bieVar.b = (byte) (b3 | b2);
                    }
                    if (hh7.N4(document)) {
                        bieVar.l = -1;
                        bieVar.b = (byte) (bieVar.b | 8);
                    }
                    f17Var.s.H = new ArrayList();
                    f17Var.s.H.add(bieVar);
                }
            }
            hashMap.put(-1, f17Var);
            ChatAttachAlertPhotoLayout.W1.add(-1);
            s42Var.g3.I0(7, true, false, 0, 0, 0L, s42Var.w0(), false, 0L);
            if (!ge0Var.T) {
                e eVar = s42Var.n1;
                if (eVar != null) {
                    eVar.removeSelfFromStack();
                }
                ge0Var.finishFragment();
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
            q28.e().k(q28.A4, new Object[0]);
        }
        this.K.addUpdateListener(new t40(b2, this, z2));
        this.K.addListener(new y5(this, z, z2, b));
        ValueAnimator valueAnimator = this.K;
        if (z3) {
            valueAnimator.setInterpolator(c93.h);
            this.K.setDuration(350L);
            this.K.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(c93.f);
            this.K.setDuration(250L);
        }
        this.K.start();
    }

    public final void w0(boolean z, long j, TLRPC.Document document) {
        xd0 xd0Var = this.a;
        xd0Var.a = j;
        xd0Var.b = document;
        ee0 ee0Var = xd0Var.c;
        if (j == 0) {
            ee0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Y(mz5.b(document), "100_100", null, null, aw3.f(document, fqd.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            ee0Var.setAnimatedEmojiDrawable(new pn(14, this.currentAccount, j));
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
        float f2 = ((this.d - this.c) - an.m) * f;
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
        xd0 xd0Var = this.a;
        if (xd0Var == null) {
            return;
        }
        be0 be0Var = new be0();
        int[] iArr = i0[0];
        be0Var.c = iArr[0];
        be0Var.d = iArr[1];
        be0Var.e = iArr[2];
        be0Var.f = iArr[3];
        xd0Var.b(be0Var, false);
        B0();
        xd0 xd0Var2 = this.a;
        xd0Var2.a = j;
        xd0Var2.c.setAnimatedEmojiDrawable(new pn(14, this.currentAccount, j));
        this.M.I1(be0Var);
        this.b.setForUser(false);
    }

    public final void z0(ie0 ie0Var) {
        be0 backgroundGradient = ie0Var.getBackgroundGradient();
        xd0 xd0Var = this.a;
        if (xd0Var == null) {
            return;
        }
        xd0Var.b(backgroundGradient, false);
        B0();
        if (ie0Var.getAnimatedEmoji() != null) {
            long h = ie0Var.getAnimatedEmoji().h();
            xd0 xd0Var2 = this.a;
            xd0Var2.a = h;
            xd0Var2.c.setAnimatedEmojiDrawable(new pn(14, this.currentAccount, h));
        }
        this.M.I1(backgroundGradient);
        this.b.setForUser(false);
    }
}
