// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cx2 {
    public static TextPaint f0;
    public static volatile cx2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public u08 C;
    private Path D;
    public boolean E;
    public float F;
    public StaticLayout G;
    public long H;
    public int I;
    public Drawable J;
    public boolean K;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout L;
    public float M;
    public final Paint N;
    public yn8 O;
    public e21 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final yw2 U;
    public int V;
    public TLRPC.Document W;
    public dba X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public trb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public nr6 j;
    public m8 k;
    public ax2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final f15 s;
    public final ll0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public zc y;
    public st z;
    public float e = 0.0f;
    public os5 q = os5.e;

    public cx2() {
        f15 f15Var = new f15();
        this.s = f15Var;
        this.t = new ll0(f15Var, f15Var, f15Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = hl.M(200.0f);
        this.N = new Paint(1);
        this.U = new yw2(this);
    }

    public static cx2 e() {
        cx2 cx2Var;
        cx2 cx2Var2 = g0;
        if (cx2Var2 != null) {
            return cx2Var2;
        }
        synchronized (PhotoViewer.class) {
            cx2Var = g0;
            if (cx2Var == null) {
                cx2Var = new cx2();
                g0 = cx2Var;
            }
        }
        return cx2Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        f99 f99Var;
        String str2;
        f99 f99Var2;
        ax2 ax2Var = this.l;
        if (ax2Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll d = ax2Var.d();
        TLRPC.PollAnswer g = this.l.g();
        if (d == null || d.poll == null || g == null) {
            return false;
        }
        TLRPC.PollAnswerVoters E1 = a77.E1(d, g.option);
        boolean z = E1 != null && E1.voters > 0 && a77.A(d);
        boolean z2 = (a77.V4(d) || d.poll.closed || this.l.c()) ? false : true;
        boolean z3 = !z2 && a77.D(d);
        if (z) {
            f99 f99Var3 = new f99(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            jw5 jw5Var = new jw5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = jw5Var.G;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = xrb.E8;
            jw5Var.W(xrb.p1(0.06f, xrb.v0(i3, this.c0)));
            ol0 k = cyd.k(this.c0);
            if (view != null) {
                f99Var = f99Var3;
                str2 = null;
                jl0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                f99Var = f99Var3;
                str2 = null;
            }
            jw5Var.b(R.drawable.ic_ab_back, xd6.M0(2131753741, str2), new qw2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            jw5Var.k();
            a77 x = this.l.x();
            Activity activity = this.w;
            if ((activity instanceof LaunchActivity) && x != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.N() == null || launchActivity.N().getLastFragment() == null) ? null : launchActivity.N().getLastFragment();
                if (lastFragment != null) {
                    odc a = f99Var.a(lastFragment, a77.B0(x.k), x.e1(), g.option, E1.voters, new ux1((Object) this, (Object) lastFragment, (byte) 11));
                    f99Var2 = f99Var;
                    jw5Var.q(a);
                    f99Var2.setText(xd6.G(E1.voters, "PollVotesCount", new Object[0]));
                    f99Var2.a.d(E1.recent_voters, false);
                    f99Var2.setLayoutParams(rwe.o(-1, 48));
                    int i4 = xrb.I5;
                    hf0 Y = xrb.Y(xrb.v0(i4, this.c0), 12, 0);
                    rsb M = vsb.M(i4);
                    trb trbVar = this.c0;
                    f99Var2.setBackground(Y);
                    vsb.j(f99Var2, Y, null, M, trbVar);
                    f99Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(f99Var2);
                    View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    vsb.i(j8Var, vsb.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var.setLayoutParams(rwe.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                }
            }
            f99Var2 = f99Var;
            f99Var2.setText(xd6.G(E1.voters, "PollVotesCount", new Object[0]));
            f99Var2.a.d(E1.recent_voters, false);
            f99Var2.setLayoutParams(rwe.o(-1, 48));
            int i42 = xrb.I5;
            hf0 Y2 = xrb.Y(xrb.v0(i42, this.c0), 12, 0);
            rsb M2 = vsb.M(i42);
            trb trbVar2 = this.c0;
            f99Var2.setBackground(Y2);
            vsb.j(f99Var2, Y2, null, M2, trbVar2);
            f99Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(f99Var2);
            View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            j8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            vsb.i(j8Var2, vsb.K(0.06f, i3), this.c0);
            i = -1;
            j8Var2.setLayoutParams(rwe.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, xd6.M0(2131746875, null), false, this.c0).setOnClickListener(new pw2(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, xd6.M0(2131743471, str), false, this.c0).setOnClickListener(new pw2(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            j8Var3.setTag(R.id.fit_width_tag, 1);
            vsb.i(j8Var3, vsb.K(f2, xrb.E8), this.c0);
            j8Var3.setLayoutParams(rwe.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(j8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        hl.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        hl.e3(new nw2(this, (byte) 0), 200L);
        yn8 yn8Var = this.O;
        if (yn8Var != null) {
            yn8Var.animate().alpha(0.0f).translationY(hl.M(56.0f)).setDuration(150L).setInterpolator(v43.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(v43.f).start();
        }
        lq7.e().k(lq7.k1, 8);
    }

    public final void c() {
        p53 reactionsWindow;
        e21 e21Var = this.P;
        if (e21Var != null && (reactionsWindow = e21Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        m8 m8Var = this.k;
        if (m8Var != null) {
            m8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            tn8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(hl.M(-12.0f)), v43.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final /* synthetic */ void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.v0(true, false);
        this.v = bitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(15.0f, 15.0f);
        bitmapShader.setLocalMatrix(matrix);
        if (Build.VERSION.SDK_INT >= 33) {
            bitmapShader.setFilterMode(2);
        }
        Paint paint = this.N;
        paint.setFilterBitmap(true);
        paint.setShader(bitmapShader);
        f15 f15Var = this.s;
        f15Var.a(bitmap2);
        uk0.c(f15Var, this.y);
        this.t.d();
        this.e0 = false;
        st stVar = this.z;
        if (stVar != null) {
            stVar.invalidate();
        }
    }

    public final void g(Canvas canvas) {
        int min;
        Drawable drawable;
        if (this.z != null) {
            boolean z = this.K;
            byte b = 1;
            ImageReceiver imageReceiver = this.A;
            if (z && this.v == null && this.w != null && !this.e0) {
                this.e0 = true;
                imageReceiver.v0(false, false);
                dy9.d(new u82(this, (byte) 11));
            }
            if (this.v != null) {
                boolean z2 = this.K;
                float f = this.M;
                if (z2) {
                    if (f != 1.0f) {
                        float f2 = f + 0.13333334f;
                        this.M = f2;
                        if (f2 > 1.0f) {
                            this.M = 1.0f;
                        }
                        this.z.invalidate();
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.13333334f;
                    this.M = f3;
                    if (f3 < 0.0f) {
                        this.M = 0.0f;
                    }
                    this.z.invalidate();
                }
                float f4 = this.M;
                if (f4 != 0.0f && this.v != null) {
                    Paint paint = this.N;
                    paint.setAlpha((int) (f4 * 255.0f));
                    if (paint.getAlpha() != 255) {
                        canvas.drawColor(xrb.p1(this.M, xrb.v0(xrb.a7, this.c0)));
                    }
                    canvas.drawPaint(paint);
                }
            }
            int i = (int) (this.F * 180.0f);
            ColorDrawable colorDrawable = this.u;
            colorDrawable.setAlpha(i);
            colorDrawable.setBounds(0, 0, this.z.getWidth(), this.z.getHeight());
            colorDrawable.draw(canvas);
            canvas.save();
            os5 os5Var = this.q;
            int i2 = os5Var.d;
            int i3 = os5Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - hl.M(40.0f);
            } else {
                boolean z3 = this.S;
                st stVar = this.z;
                min = (int) (z3 ? Math.min(stVar.getWidth(), this.z.getHeight() - i4) - hl.O(40.0f) : Math.min(stVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? hl.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += hl.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, hl.M(70.0f));
            }
            boolean z4 = this.S;
            float f5 = this.F;
            ImageReceiver imageReceiver2 = this.B;
            if (z4) {
                float f6 = i5;
                float f7 = 0.6669f * f6;
                imageReceiver.setAlpha(f5);
                float f8 = f6 - f7;
                float f9 = f6 / 2.0f;
                imageReceiver.i0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.h(canvas, null);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i5) / 2.0f;
                imageReceiver2.i0(f10, f10, f6, f6);
                imageReceiver2.h(canvas, null);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i5) / 2.0f;
                float f12 = i5;
                imageReceiver.i0(f11, f11, f12, f12);
                imageReceiver.h(canvas, null);
            }
            if (this.C != null) {
                canvas.save();
                float f13 = (-i5) / 2.0f;
                canvas.translate(f13, f13);
                float f14 = i5;
                canvas.scale(f14 / this.C.getWidth(), f14 / this.C.getHeight());
                this.C.setAlpha(this.F);
                Path path = this.D;
                if (path == null) {
                    path = new Path();
                    this.D = path;
                }
                path.rewind();
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, this.C.getWidth(), this.C.getHeight());
                float f15 = f14 / 8.0f;
                this.D.addRoundRect(rectF, f15, f15, Path.Direction.CW);
                canvas.clipPath(this.D);
                this.C.draw(canvas);
                canvas.restore();
            }
            if (this.V == 1 && !this.m && (drawable = this.J) != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.J.getIntrinsicHeight();
                int M = (int) (imageReceiver.Q0.top - hl.M(((this.d / hl.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - hl.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - hl.M(30.0f));
                }
                f0.setAlpha((int) (this.F * 255.0f));
                this.G.draw(canvas);
            }
            canvas.restore();
            boolean z5 = this.E;
            float f16 = this.F;
            if (z5) {
                if (f16 != 1.0f) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - this.H;
                    this.H = currentTimeMillis;
                    this.F = (j / 120.0f) + this.F;
                    this.z.invalidate();
                    if (this.F > 1.0f) {
                        this.F = 1.0f;
                        return;
                    }
                    return;
                }
                return;
            }
            if (f16 != 0.0f) {
                long currentTimeMillis2 = System.currentTimeMillis();
                long j2 = currentTimeMillis2 - this.H;
                this.H = currentTimeMillis2;
                this.F -= j2 / 120.0f;
                this.z.invalidate();
                float f17 = this.F;
                if (f17 < 0.0f) {
                    this.F = 0.0f;
                    f17 = 0.0f;
                }
                if (f17 == 0.0f) {
                    imageReceiver.g0(null);
                    hl.L3(this.w);
                    hl.d3(new nw2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    hl.U3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, ra9 ra9Var, ax2 ax2Var, trb trbVar) {
        int i;
        this.l = ax2Var;
        if (ax2Var != null) {
            this.m = ax2Var.i();
            this.n = this.l.n();
        }
        ax2 ax2Var2 = this.l;
        if ((ax2Var2 == null || ax2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = ra9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = ra9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top > y || bottom < y || left > x || right < x) {
                        i2++;
                    } else {
                        boolean z = childAt instanceof s6b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((s6b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof p6b) {
                            if (((p6b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof gx2) {
                                gx2 gx2Var = (gx2) childAt;
                                if (gx2Var.a.n() != null) {
                                    byte b = gx2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && gx2Var.w) {
                                        imageReceiver.q0(hl.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof qy3) {
                                imageReceiver.q0(0);
                            } else if (!(childAt instanceof j24) || ((j24) childAt).getSpan() == null) {
                                if ((childAt instanceof wib) && (((wib) childAt).b instanceof wl)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            } else {
                                imageReceiver.q0(0);
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            nr6 nr6Var = new nr6((Object) this, (Object) ra9Var, i, (Object) trbVar, (byte) 18);
                            this.j = nr6Var;
                            hl.e3(nr6Var, 200L);
                            return true;
                        }
                    }
                } else {
                    break;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(MotionEvent motionEvent, ra9 ra9Var, Object obj, ax2 ax2Var, trb trbVar) {
        int i;
        int i2;
        ax2 ax2Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = ax2Var;
        if (ax2Var != null) {
            this.m = ax2Var.i();
            this.n = this.l.n();
        }
        ax2 ax2Var3 = this.l;
        if ((ax2Var3 == null || ax2Var3.h()) && (this.j != null || this.E)) {
            byte b = 2;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                hl.e3(new mv2(ra9Var, obj, b), 150L);
                nr6 nr6Var = this.j;
                if (nr6Var != null) {
                    hl.r(nr6Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof s6b) {
                            ((s6b) view3).setScaled(false);
                        } else if (view3 instanceof p6b) {
                            ((p6b) view3).setScaled(false);
                        } else if (view3 instanceof gx2) {
                            ((gx2) view3).setScaled(false);
                        }
                        this.h = null;
                    }
                }
            } else if (motionEvent.getAction() != 0) {
                if (this.E) {
                    if (motionEvent.getAction() == 2) {
                        if (this.V != 1 || this.m) {
                            int x = (int) motionEvent.getX();
                            int y = (int) motionEvent.getY();
                            int childCount = ra9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = ra9Var.getChildAt(i3);
                                    if (childAt == null) {
                                        break;
                                    }
                                    int top = childAt.getTop();
                                    int bottom = childAt.getBottom();
                                    int left = childAt.getLeft();
                                    int right = childAt.getRight();
                                    if (top > y || bottom < y || left > x || right < x) {
                                        i3++;
                                    } else {
                                        boolean z = childAt instanceof s6b;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.q0(0);
                                        } else if (childAt instanceof p6b) {
                                            imageReceiver.q0(0);
                                        } else {
                                            if (childAt instanceof gx2) {
                                                gx2 gx2Var = (gx2) childAt;
                                                byte b2 = gx2Var.Q;
                                                if (b2 == 6) {
                                                    imageReceiver.q0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && gx2Var.w) {
                                                    imageReceiver.q0(hl.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof qy3) {
                                                    imageReceiver.q0(0);
                                                } else if (!(childAt instanceof j24) || ((j24) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.q0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                ax2Var2 = this.l;
                                                if (ax2Var2 != null) {
                                                    ax2Var2.q();
                                                }
                                                view = this.h;
                                                if (!(view instanceof s6b)) {
                                                    ((s6b) view).setScaled(false);
                                                } else if (view instanceof p6b) {
                                                    ((p6b) view).setScaled(false);
                                                } else if (view instanceof gx2) {
                                                    ((gx2) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                hl.S3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof s6b)) {
                                                    s6b s6bVar = (s6b) view2;
                                                    TLRPC.Document sticker = s6bVar.getSticker();
                                                    dba stickerPath = s6bVar.getStickerPath();
                                                    String V = a77.V(s6bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    ax2 ax2Var4 = this.l;
                                                    j(sticker, stickerPath, V, ax2Var4 != null ? ax2Var4.E(false) : null, null, i, s6bVar.E, s6bVar.getParentObject(), trbVar, 0);
                                                    s6bVar.setScaled(true);
                                                } else if (view2 instanceof p6b) {
                                                    p6b p6bVar = (p6b) view2;
                                                    TLRPC.Document sticker2 = p6bVar.getSticker();
                                                    String V2 = a77.V(p6bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    ax2 ax2Var5 = this.l;
                                                    j(sticker2, null, V2, ax2Var5 != null ? ax2Var5.E(false) : null, null, i, false, p6bVar.getParentObject(), trbVar, 0);
                                                    p6bVar.setScaled(true);
                                                    this.i = p6bVar.h;
                                                } else if (view2 instanceof gx2) {
                                                    gx2 gx2Var2 = (gx2) view2;
                                                    TLRPC.Document document2 = gx2Var2.getDocument();
                                                    ax2 ax2Var6 = this.l;
                                                    j(document2, null, null, ax2Var6 != null ? ax2Var6.E(true) : null, gx2Var2.getBotInlineResult(), i, false, gx2Var2.getBotInlineResult() != null ? gx2Var2.getInlineBot() : gx2Var2.getParentObject(), trbVar, 0);
                                                    if (i != 1 || this.m) {
                                                        gx2Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof qy3) {
                                                    TLRPC.Document document3 = ((qy3) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, a77.V(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, trbVar, 0);
                                                    }
                                                } else if (view2 instanceof j24) {
                                                    hm span = ((j24) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = wl.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, a77.V(document, null, Integer.valueOf(this.r)), null, null, i, false, null, trbVar, 0);
                                                    }
                                                } else if (view2 instanceof wib) {
                                                    Drawable drawable = ((wib) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof wl ? ((wl) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, a77.V(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, trbVar, 0);
                                                    }
                                                }
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                    Vibrator vibrator = (Vibrator) this.z.getContext().getSystemService("vibrator");
                                                    if (this.d0 == null) {
                                                        this.d0 = VibrationEffect.createWaveform(new long[]{0, 2}, -1);
                                                    }
                                                    vibrator.cancel();
                                                    vibrator.vibrate(this.d0);
                                                    return true;
                                                }
                                            }
                                        }
                                        i = 0;
                                        if (i != -1) {
                                            ax2Var2 = this.l;
                                            if (ax2Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof s6b)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            hl.S3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof s6b)) {
                                            }
                                            if (Build.VERSION.SDK_INT >= 26) {
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                        } else if (!this.K) {
                            if (this.F == 1.0f) {
                                if (this.c == -10000.0f) {
                                    this.c = motionEvent.getY();
                                    this.d = 0.0f;
                                    this.e = 0.0f;
                                    return true;
                                }
                                float y2 = motionEvent.getY();
                                float f = (y2 - this.c) + this.d;
                                this.d = f;
                                this.c = y2;
                                if (f > 0.0f) {
                                    this.d = 0.0f;
                                } else if (f < (-hl.M(60.0f))) {
                                    this.d = -hl.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = hl.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-hl.M(55.0f))) {
                                    yw2 yw2Var = this.U;
                                    hl.r(yw2Var);
                                    yw2Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        hl.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > hl.M(10.0f)) {
                        hl.r(this.j);
                        this.j = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x028c  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(TLRPC.Document document, dba dbaVar, String str, String str2, TLRPC.BotInlineResult botInlineResult, int i, boolean z, Object obj, trb trbVar, int i2) {
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        ?? r14;
        TLRPC.InputStickerSet inputStickerSet;
        ImageReceiver imageReceiver4;
        ImageReceiver imageReceiver5;
        String str3;
        int i3;
        boolean z2;
        if (this.w == null || this.y == null) {
            return;
        }
        this.c0 = trbVar;
        this.p = z;
        this.G = null;
        this.u.setColor((hl.B(xrb.v0(xrb.d6, trbVar)) > 0.721f ? 1 : (hl.B(xrb.v0(xrb.d6, trbVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.p1 = null;
        ImageReceiver imageReceiver7 = this.B;
        yw2 yw2Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && dbaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(hl.M(24.0f));
            }
            imageReceiver.f();
            this.S = false;
            if (document != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        inputStickerSet = null;
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i4);
                    int i5 = i4;
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null) {
                        break;
                    } else {
                        i4 = i5 + 1;
                    }
                }
                if (str != null) {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                    this.G = new StaticLayout(hl.H2(TextUtils.ellipsize(bw3.m(str, f0.getFontMetricsInt(), false, null, 0), f0, hl.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, hl.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (inputStickerSet != null || i == 2) {
                    hl.r(yw2Var);
                    str3 = "…";
                    hl.e3(yw2Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet n0 = qu6.d0(this.r).n0(inputStickerSet, true);
                if (n0 != null && n0.documents.isEmpty()) {
                    inputStickerSet = null;
                }
                this.a0 = inputStickerSet;
                TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
                if (a77.N4(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Z(mp5.b(document), null, mp5.c(x, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.b0(mp5.b(document), null, mp5.c(x, document), null, "webp", this.a0, 1);
                    if (a77.W3(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.b0(mp5.d(a77.F1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (a77.B4(document)) {
                            imageReceiver6.p1 = xrb.n0(trbVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i6);
                                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) && !TextUtils.isEmpty(documentAttribute2.alt)) {
                                    this.G = new StaticLayout(hl.H2(TextUtils.ellipsize(bw3.m(documentAttribute2.alt, f0.getFontMetricsInt(), false, null, 0), f0, hl.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, hl.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (a77.B4(document)) {
                }
                if (this.G == null) {
                }
            } else if (dbaVar != null) {
                imageReceiver6.e0(dbaVar.a, null, null, dbaVar.e ? "tgs" : null, 0L);
                if (dbaVar.g != null) {
                    if (this.C == null) {
                        u08 u08Var = new u08(this.z.getContext());
                        this.C = u08Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(u08Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(dbaVar.g.G, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(hl.H2(TextUtils.ellipsize(bw3.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, hl.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, hl.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                hl.r(yw2Var);
                hl.e3(yw2Var, i2 > 0 ? i2 : 1300L);
                if (imageReceiver3.y() == null) {
                    i3 = 0;
                    imageReceiver3.y().H(0);
                } else {
                    i3 = 0;
                }
                if (this.S && imageReceiver2.y() != null) {
                    imageReceiver2.y().H(i3);
                }
                this.V = i;
                this.W = document;
                this.X = dbaVar;
                this.Y = str2;
                this.Z = botInlineResult;
                this.b0 = obj;
                this.c0 = trbVar;
                this.z.invalidate();
                if (this.E) {
                    hl.e2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        ed4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    lq7.e().k(lq7.j1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize x2 = zc4.x(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize J0 = a77.J0(document);
                mp5 b = mp5.b(document);
                b.p = (byte) 2;
                if (J0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Y(b, null, mp5.d(J0, document), null, mp5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Z(b, null, mp5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (botInlineResult == null || botInlineResult.content == null) {
                    return;
                }
                TLRPC.WebDocument webDocument = botInlineResult.thumb;
                if ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) {
                    imageReceiver6.Y(mp5.p(y1d.c(botInlineResult.content)), null, mp5.p(y1d.c(botInlineResult.thumb)), null, mp5.p(y1d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                } else {
                    imageReceiver6.Z(mp5.p(y1d.c(botInlineResult.content)), null, mp5.p(y1d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                }
            }
            hl.r(yw2Var);
            hl.e3(yw2Var, 2000L);
        }
        imageReceiver2 = imageReceiver;
        imageReceiver3 = imageReceiver6;
        if (imageReceiver3.y() == null) {
        }
        if (this.S) {
            imageReceiver2.y().H(i3);
        }
        this.V = i;
        this.W = document;
        this.X = dbaVar;
        this.Y = str2;
        this.Z = botInlineResult;
        this.b0 = obj;
        this.c0 = trbVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        nr6 nr6Var = this.j;
        if (nr6Var != null) {
            hl.r(nr6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof s6b) {
                ((s6b) view).setScaled(false);
            } else if (view instanceof p6b) {
                ((p6b) view).setScaled(false);
            } else if (view instanceof gx2) {
                ((gx2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(ax2 ax2Var) {
        this.l = ax2Var;
        if (ax2Var != null) {
            this.m = ax2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = wec.t0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(R.drawable.preview_arrow);
        this.y = new zc((byte) 16, (Context) activity, (Object) this);
        xmc xmcVar = new xmc(this.y);
        zc zcVar = this.y;
        ll0 ll0Var = this.t;
        ll0Var.h = xmcVar;
        ll0Var.i = zcVar;
        ll0Var.g = new gc9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        zc zcVar2 = this.y;
        ow2 ow2Var = new ow2(this);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(zcVar2, ow2Var);
        st stVar = new st(this, activity);
        this.z = stVar;
        stVar.setFocusable(false);
        this.y.addView(this.z, rwe.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        ef7.s1(this.r);
        this.I = ef7.d1().getInt("kbd_height", hl.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        hl.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof s6b)) {
            return false;
        }
        Activity X = hl.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        s6b s6bVar = (s6b) view;
        View view2 = this.h;
        if (view2 instanceof s6b) {
            ((s6b) view2).setScaled(false);
        } else if (view2 instanceof p6b) {
            ((p6b) view2).setScaled(false);
        } else if (view2 instanceof gx2) {
            ((gx2) view2).setScaled(false);
        }
        this.h = s6bVar;
        TLRPC.Document sticker = s6bVar.getSticker();
        dba stickerPath = s6bVar.getStickerPath();
        String V = a77.V(s6bVar.getSticker(), null, Integer.valueOf(this.r));
        ax2 ax2Var = this.l;
        j(sticker, stickerPath, V, ax2Var != null ? ax2Var.E(false) : null, null, 0, s6bVar.E, s6bVar.getParentObject(), this.c0, 0);
        yw2 yw2Var = this.U;
        hl.r(yw2Var);
        hl.e3(yw2Var, 16L);
        s6bVar.setScaled(true);
        return true;
    }
}
