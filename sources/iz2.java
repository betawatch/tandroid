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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iz2 {
    public static TextPaint f0;
    public static volatile iz2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public e68 C;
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
    public ht8 O;
    public m31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ez2 U;
    public int V;
    public TLRPC.Document W;
    public jga X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public yxb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public mv6 j;
    public o8 k;
    public gz2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final h55 s;
    public final tm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public kd y;
    public m7a z;
    public float e = 0.0f;
    public uw5 q = uw5.e;

    public iz2() {
        h55 h55Var = new h55();
        this.s = h55Var;
        this.t = new tm0(h55Var, h55Var, h55Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = bm.M(200.0f);
        this.N = new Paint(1);
        this.U = new ez2(this);
    }

    public static iz2 e() {
        iz2 iz2Var;
        iz2 iz2Var2 = g0;
        if (iz2Var2 != null) {
            return iz2Var2;
        }
        synchronized (PhotoViewer.class) {
            iz2Var = g0;
            if (iz2Var == null) {
                iz2Var = new iz2();
                g0 = iz2Var;
            }
        }
        return iz2Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        se9 se9Var;
        String str2;
        se9 se9Var2;
        gz2 gz2Var = this.l;
        if (gz2Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll d = gz2Var.d();
        TLRPC.PollAnswer g = this.l.g();
        if (d == null || d.poll == null || g == null) {
            return false;
        }
        TLRPC.PollAnswerVoters F1 = ab7.F1(d, g.option);
        boolean z = F1 != null && F1.voters > 0 && ab7.A(d);
        boolean z2 = (ab7.Y4(d) || d.poll.closed || this.l.c()) ? false : true;
        boolean z3 = !z2 && ab7.D(d);
        if (z) {
            se9 se9Var3 = new se9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            s06 s06Var = new s06(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = s06Var.I;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = cyb.y8;
            s06Var.W(cyb.p1(0.06f, cyb.u0(i3, this.c0)));
            xm0 k = q4e.k(this.c0);
            if (view != null) {
                se9Var = se9Var3;
                str2 = null;
                rm0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                se9Var = se9Var3;
                str2 = null;
            }
            s06Var.b(R.drawable.ic_ab_back, hi6.M0(2131753742, str2), new wy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            s06Var.k();
            ab7 x = this.l.x();
            Activity activity = this.w;
            byte b2 = 12;
            if ((activity instanceof LaunchActivity) && x != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.N() == null || launchActivity.N().getLastFragment() == null) ? null : launchActivity.N().getLastFragment();
                if (lastFragment != null) {
                    wjc a = se9Var.a(lastFragment, ab7.B0(x.k), x.f1(), g.option, F1.voters, new ux1(this, lastFragment, b2));
                    se9Var2 = se9Var;
                    s06Var.q(a);
                    se9Var2.setText(hi6.G(F1.voters, "PollVotesCount", new Object[0]));
                    se9Var2.a.d(F1.recent_voters, false);
                    se9Var2.setLayoutParams(h3f.o(-1, 48));
                    int i4 = cyb.C5;
                    wv9 V = cyb.V(cyb.u0(i4, this.c0), 12, 0);
                    azb M = ezb.M(i4);
                    yxb yxbVar = this.c0;
                    se9Var2.setBackground(V);
                    ezb.j(se9Var2, V, null, M, yxbVar);
                    se9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(se9Var2);
                    View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    ezb.i(l8Var, ezb.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var.setLayoutParams(h3f.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                }
            }
            se9Var2 = se9Var;
            se9Var2.setText(hi6.G(F1.voters, "PollVotesCount", new Object[0]));
            se9Var2.a.d(F1.recent_voters, false);
            se9Var2.setLayoutParams(h3f.o(-1, 48));
            int i42 = cyb.C5;
            wv9 V2 = cyb.V(cyb.u0(i42, this.c0), 12, 0);
            azb M2 = ezb.M(i42);
            yxb yxbVar2 = this.c0;
            se9Var2.setBackground(V2);
            ezb.j(se9Var2, V2, null, M2, yxbVar2);
            se9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(se9Var2);
            View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            l8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            ezb.i(l8Var2, ezb.K(0.06f, i3), this.c0);
            i = -1;
            l8Var2.setLayoutParams(h3f.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, hi6.M0(2131746798, null), false, this.c0).setOnClickListener(new vy2(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, hi6.M0(2131743382, str), false, this.c0).setOnClickListener(new vy2(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            l8Var3.setTag(R.id.fit_width_tag, 1);
            ezb.i(l8Var3, ezb.K(f2, cyb.y8), this.c0);
            l8Var3.setLayoutParams(h3f.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        bm.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        bm.g3(new sy2(this, (byte) 0), 200L);
        ht8 ht8Var = this.O;
        if (ht8Var != null) {
            ht8Var.animate().alpha(0.0f).translationY(bm.M(56.0f)).setDuration(150L).setInterpolator(f73.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(f73.f).start();
        }
        rv7.e().k(rv7.m1, 8);
    }

    public final void c() {
        z73 reactionsWindow;
        m31 m31Var = this.P;
        if (m31Var != null && (reactionsWindow = m31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        o8 o8Var = this.k;
        if (o8Var != null) {
            o8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            ct8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(bm.M(-12.0f)), f73.h, 320L);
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
        h55 h55Var = this.s;
        h55Var.c(bitmap2);
        em0.d(h55Var, this.y);
        this.t.d();
        this.e0 = false;
        m7a m7aVar = this.z;
        if (m7aVar != null) {
            m7aVar.invalidate();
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
                j3a.d(new la2(this, (byte) 11));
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
                        canvas.drawColor(cyb.p1(this.M, cyb.u0(cyb.U6, this.c0)));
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
            uw5 uw5Var = this.q;
            int i2 = uw5Var.d;
            int i3 = uw5Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - bm.M(40.0f);
            } else {
                boolean z3 = this.S;
                m7a m7aVar = this.z;
                min = (int) (z3 ? Math.min(m7aVar.getWidth(), this.z.getHeight() - i4) - bm.O(40.0f) : Math.min(m7aVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? bm.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += bm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, bm.M(70.0f));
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
                RectF rectF = bm.P;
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
                int M = (int) (imageReceiver.Q0.top - bm.M(((this.d / bm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - bm.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - bm.M(30.0f));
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
                    bm.N3(this.w);
                    bm.f3(new sy2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    bm.W3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, dg9 dg9Var, gz2 gz2Var, yxb yxbVar) {
        int i;
        this.l = gz2Var;
        if (gz2Var != null) {
            this.m = gz2Var.j();
            this.n = this.l.o();
        }
        gz2 gz2Var2 = this.l;
        if ((gz2Var2 == null || gz2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = dg9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = dg9Var.getChildAt(i2);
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
                        boolean z = childAt instanceof ucb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((ucb) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof rcb) {
                            if (((rcb) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof mz2) {
                                mz2 mz2Var = (mz2) childAt;
                                if (mz2Var.a.n() != null) {
                                    byte b = mz2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && mz2Var.w) {
                                        imageReceiver.q0(bm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof e14) {
                                imageReceiver.q0(0);
                            } else if (!(childAt instanceof x44) || ((x44) childAt).getSpan() == null) {
                                if ((childAt instanceof apb) && (((apb) childAt).b instanceof qm)) {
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
                            mv6 mv6Var = new mv6((Object) this, (Object) dg9Var, i, (Object) yxbVar, (byte) 18);
                            this.j = mv6Var;
                            bm.g3(mv6Var, 200L);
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
    public final boolean i(MotionEvent motionEvent, dg9 dg9Var, Object obj, gz2 gz2Var, yxb yxbVar) {
        int i;
        int i2;
        gz2 gz2Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = gz2Var;
        if (gz2Var != null) {
            this.m = gz2Var.j();
            this.n = this.l.o();
        }
        gz2 gz2Var3 = this.l;
        byte b = 0;
        if ((gz2Var3 == null || gz2Var3.h()) && (this.j != null || this.E)) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                bm.g3(new ty2(dg9Var, obj, b), 150L);
                mv6 mv6Var = this.j;
                if (mv6Var != null) {
                    bm.r(mv6Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof ucb) {
                            ((ucb) view3).setScaled(false);
                        } else if (view3 instanceof rcb) {
                            ((rcb) view3).setScaled(false);
                        } else if (view3 instanceof mz2) {
                            ((mz2) view3).setScaled(false);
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
                            int childCount = dg9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = dg9Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof ucb;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.q0(0);
                                        } else if (childAt instanceof rcb) {
                                            imageReceiver.q0(0);
                                        } else {
                                            if (childAt instanceof mz2) {
                                                mz2 mz2Var = (mz2) childAt;
                                                byte b2 = mz2Var.Q;
                                                if (b2 == 6) {
                                                    imageReceiver.q0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && mz2Var.w) {
                                                    imageReceiver.q0(bm.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof e14) {
                                                    imageReceiver.q0(0);
                                                } else if (!(childAt instanceof x44) || ((x44) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.q0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                gz2Var2 = this.l;
                                                if (gz2Var2 != null) {
                                                    gz2Var2.r();
                                                }
                                                view = this.h;
                                                if (!(view instanceof ucb)) {
                                                    ((ucb) view).setScaled(false);
                                                } else if (view instanceof rcb) {
                                                    ((rcb) view).setScaled(false);
                                                } else if (view instanceof mz2) {
                                                    ((mz2) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                bm.U3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof ucb)) {
                                                    ucb ucbVar = (ucb) view2;
                                                    TLRPC.Document sticker = ucbVar.getSticker();
                                                    jga stickerPath = ucbVar.getStickerPath();
                                                    String V = ab7.V(ucbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    gz2 gz2Var4 = this.l;
                                                    j(sticker, stickerPath, V, gz2Var4 != null ? gz2Var4.D(false) : null, null, i, ucbVar.E, ucbVar.getParentObject(), yxbVar, 0);
                                                    ucbVar.setScaled(true);
                                                } else if (view2 instanceof rcb) {
                                                    rcb rcbVar = (rcb) view2;
                                                    TLRPC.Document sticker2 = rcbVar.getSticker();
                                                    String V2 = ab7.V(rcbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    gz2 gz2Var5 = this.l;
                                                    j(sticker2, null, V2, gz2Var5 != null ? gz2Var5.D(false) : null, null, i, false, rcbVar.getParentObject(), yxbVar, 0);
                                                    rcbVar.setScaled(true);
                                                    this.i = rcbVar.h;
                                                } else if (view2 instanceof mz2) {
                                                    mz2 mz2Var2 = (mz2) view2;
                                                    TLRPC.Document document2 = mz2Var2.getDocument();
                                                    gz2 gz2Var6 = this.l;
                                                    j(document2, null, null, gz2Var6 != null ? gz2Var6.D(true) : null, mz2Var2.getBotInlineResult(), i, false, mz2Var2.getBotInlineResult() != null ? mz2Var2.getInlineBot() : mz2Var2.getParentObject(), yxbVar, 0);
                                                    if (i != 1 || this.m) {
                                                        mz2Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof e14) {
                                                    TLRPC.Document document3 = ((e14) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, ab7.V(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, yxbVar, 0);
                                                    }
                                                } else if (view2 instanceof x44) {
                                                    bn span = ((x44) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = qm.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, ab7.V(document, null, Integer.valueOf(this.r)), null, null, i, false, null, yxbVar, 0);
                                                    }
                                                } else if (view2 instanceof apb) {
                                                    Drawable drawable = ((apb) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof qm ? ((qm) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, ab7.V(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, yxbVar, 0);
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
                                            gz2Var2 = this.l;
                                            if (gz2Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof ucb)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            bm.U3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof ucb)) {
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
                                } else if (f < (-bm.M(60.0f))) {
                                    this.d = -bm.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = bm.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-bm.M(55.0f))) {
                                    ez2 ez2Var = this.U;
                                    bm.r(ez2Var);
                                    ez2Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        bm.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > bm.M(10.0f)) {
                        bm.r(this.j);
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
    public final void j(TLRPC.Document document, jga jgaVar, String str, String str2, TLRPC.BotInlineResult botInlineResult, int i, boolean z, Object obj, yxb yxbVar, int i2) {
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
        this.c0 = yxbVar;
        this.p = z;
        this.G = null;
        this.u.setColor((bm.B(cyb.u0(cyb.X5, yxbVar)) > 0.721f ? 1 : (bm.B(cyb.u0(cyb.X5, yxbVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.p1 = null;
        ImageReceiver imageReceiver7 = this.B;
        ez2 ez2Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && jgaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(bm.M(24.0f));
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
                    this.G = new StaticLayout(bm.J2(TextUtils.ellipsize(qy3.m(str, f0.getFontMetricsInt(), false, null, 0), f0, bm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, bm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (inputStickerSet != null || i == 2) {
                    bm.r(ez2Var);
                    str3 = "…";
                    bm.g3(ez2Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet n0 = py6.d0(this.r).n0(inputStickerSet, true);
                if (n0 != null && n0.documents.isEmpty()) {
                    inputStickerSet = null;
                }
                this.a0 = inputStickerSet;
                TLRPC.PhotoSize x = wf4.x(document.thumbs, 90, false, null, false);
                if (ab7.Q4(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Z(st5.b(document), null, st5.c(x, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.b0(st5.b(document), null, st5.c(x, document), null, "webp", this.a0, 1);
                    if (ab7.Y3(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.b0(st5.d(ab7.G1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (ab7.D4(document)) {
                            imageReceiver6.p1 = cyb.l0(yxbVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i6);
                                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) && !TextUtils.isEmpty(documentAttribute2.alt)) {
                                    this.G = new StaticLayout(bm.J2(TextUtils.ellipsize(qy3.m(documentAttribute2.alt, f0.getFontMetricsInt(), false, null, 0), f0, bm.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, bm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (ab7.D4(document)) {
                }
                if (this.G == null) {
                }
            } else if (jgaVar != null) {
                imageReceiver6.e0(jgaVar.a, null, null, jgaVar.e ? "tgs" : null, 0L);
                if (jgaVar.g != null) {
                    if (this.C == null) {
                        e68 e68Var = new e68(this.z.getContext());
                        this.C = e68Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(e68Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(jgaVar.g.G, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(bm.J2(TextUtils.ellipsize(qy3.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, bm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, bm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                bm.r(ez2Var);
                bm.g3(ez2Var, i2 > 0 ? i2 : 1300L);
                if (imageReceiver3.y() == null) {
                    i3 = 0;
                    imageReceiver3.y().I(0);
                } else {
                    i3 = 0;
                }
                if (this.S && imageReceiver2.y() != null) {
                    imageReceiver2.y().I(i3);
                }
                this.V = i;
                this.W = document;
                this.X = jgaVar;
                this.Y = str2;
                this.Z = botInlineResult;
                this.b0 = obj;
                this.c0 = yxbVar;
                this.z.invalidate();
                if (this.E) {
                    bm.g2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        bg4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    rv7.e().k(rv7.l1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize x2 = wf4.x(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize K0 = ab7.K0(document);
                st5 b = st5.b(document);
                b.p = (byte) 2;
                if (K0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Y(b, null, st5.d(K0, document), null, st5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Z(b, null, st5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (botInlineResult == null || botInlineResult.content == null) {
                    return;
                }
                TLRPC.WebDocument webDocument = botInlineResult.thumb;
                if ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) {
                    imageReceiver6.Y(st5.p(k8d.c(botInlineResult.content)), null, st5.p(k8d.c(botInlineResult.thumb)), null, st5.p(k8d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                } else {
                    imageReceiver6.Z(st5.p(k8d.c(botInlineResult.content)), null, st5.p(k8d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                }
            }
            bm.r(ez2Var);
            bm.g3(ez2Var, 2000L);
        }
        imageReceiver2 = imageReceiver;
        imageReceiver3 = imageReceiver6;
        if (imageReceiver3.y() == null) {
        }
        if (this.S) {
            imageReceiver2.y().I(i3);
        }
        this.V = i;
        this.W = document;
        this.X = jgaVar;
        this.Y = str2;
        this.Z = botInlineResult;
        this.b0 = obj;
        this.c0 = yxbVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        mv6 mv6Var = this.j;
        if (mv6Var != null) {
            bm.r(mv6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof ucb) {
                ((ucb) view).setScaled(false);
            } else if (view instanceof rcb) {
                ((rcb) view).setScaled(false);
            } else if (view instanceof mz2) {
                ((mz2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(gz2 gz2Var) {
        this.l = gz2Var;
        if (gz2Var != null) {
            this.m = gz2Var.j();
            this.n = this.l.o();
        }
    }

    public final void m(Activity activity) {
        int i = dlc.t0;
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
        this.y = new kd((byte) 16, (Context) activity, (Object) this);
        gtc gtcVar = new gtc(this.y);
        kd kdVar = this.y;
        tm0 tm0Var = this.t;
        tm0Var.h = gtcVar;
        tm0Var.i = kdVar;
        tm0Var.g = new qh9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        kd kdVar2 = this.y;
        uy2 uy2Var = new uy2(this);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(kdVar2, uy2Var);
        m7a m7aVar = new m7a(this, activity);
        this.z = m7aVar;
        m7aVar.setFocusable(false);
        this.y.addView(this.z, h3f.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        lj7.s1(this.r);
        this.I = lj7.d1().getInt("kbd_height", bm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        bm.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof ucb)) {
            return false;
        }
        Activity X = bm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        ucb ucbVar = (ucb) view;
        View view2 = this.h;
        if (view2 instanceof ucb) {
            ((ucb) view2).setScaled(false);
        } else if (view2 instanceof rcb) {
            ((rcb) view2).setScaled(false);
        } else if (view2 instanceof mz2) {
            ((mz2) view2).setScaled(false);
        }
        this.h = ucbVar;
        TLRPC.Document sticker = ucbVar.getSticker();
        jga stickerPath = ucbVar.getStickerPath();
        String V = ab7.V(ucbVar.getSticker(), null, Integer.valueOf(this.r));
        gz2 gz2Var = this.l;
        j(sticker, stickerPath, V, gz2Var != null ? gz2Var.D(false) : null, null, 0, ucbVar.E, ucbVar.getParentObject(), this.c0, 0);
        ez2 ez2Var = this.U;
        bm.r(ez2Var);
        bm.g3(ez2Var, 16L);
        ucbVar.setScaled(true);
        return true;
    }
}
