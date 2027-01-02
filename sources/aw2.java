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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aw2 {
    public static TextPaint f0;
    public static volatile aw2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public d18 C;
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
    public wm8 O;
    public f31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public jpd T;
    public final o1 U;
    public int V;
    public dsb W;
    public o6a X;
    public String Y;
    public ghb Z;
    public int a;
    public a5c a0;
    public int b;
    public Object b0;
    public float c;
    public ave c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public er6 j;
    public o8 k;
    public yv2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final j25 s;
    public final bn0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ke y;
    public ey9 z;
    public float e = 0.0f;
    public wr5 q = wr5.e;

    public aw2() {
        j25 j25Var = new j25();
        this.s = j25Var;
        this.t = new bn0(j25Var, j25Var, j25Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = pm.M(200.0f);
        this.N = new Paint(1);
        this.U = new o1(this, (byte) 24);
    }

    public static aw2 e() {
        aw2 aw2Var;
        aw2 aw2Var2 = g0;
        if (aw2Var2 != null) {
            return aw2Var2;
        }
        synchronized (PhotoViewer.class) {
            aw2Var = g0;
            if (aw2Var == null) {
                aw2Var = new aw2();
                g0 = aw2Var;
            }
        }
        return aw2Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        r69 r69Var;
        String str2;
        r69 r69Var2;
        yv2 yv2Var = this.l;
        if (yv2Var == null) {
            return false;
        }
        bfc r = yv2Var.r();
        boc u = this.l.u();
        if (r == null || r.poll == null || u == null) {
            return false;
        }
        coc J1 = n57.J1(r, u.option);
        boolean z = J1 != null && J1.voters > 0 && n57.A(r);
        boolean z2 = (n57.k5(r) || r.poll.closed || this.l.f()) ? false : true;
        boolean z3 = !z2 && n57.E(r);
        if (z) {
            r69 r69Var3 = new r69(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            uv5 uv5Var = new uv5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = uv5Var.I;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = eve.y8;
            uv5Var.W(eve.q1(0.06f, eve.u0(i3, this.c0)));
            en0 k = n3h.k(this.c0);
            if (view != null) {
                r69Var = r69Var3;
                str2 = null;
                zm0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                r69Var = r69Var3;
                str2 = null;
            }
            uv5Var.b(R.drawable.ic_ab_back, md6.M0(2131753710, str2), new qv2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            uv5Var.k();
            n57 b1 = this.l.b1();
            Activity activity = this.w;
            byte b2 = 12;
            if ((activity instanceof LaunchActivity) && b1 != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.O() == null || launchActivity.O().getLastFragment() == null) ? null : launchActivity.O().getLastFragment();
                if (lastFragment != null) {
                    ogf a = r69Var.a(lastFragment, n57.E0(b1.k), b1.j1(), u.option, J1.voters, new aw1(this, lastFragment, b2));
                    r69Var2 = r69Var;
                    uv5Var.q(a);
                    r69Var2.setText(md6.G(J1.voters, "PollVotesCount", new Object[0]));
                    r69Var2.a.d(J1.recent_voters, false);
                    r69Var2.setLayoutParams(f2i.o(-1, 48));
                    int i4 = eve.C5;
                    km9 W = eve.W(eve.u0(i4, this.c0), 12, 0);
                    bwe M = fwe.M(i4);
                    ave aveVar = this.c0;
                    r69Var2.setBackground(W);
                    fwe.j(r69Var2, W, null, M, aveVar);
                    r69Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(r69Var2);
                    View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    fwe.i(l8Var, fwe.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var.setLayoutParams(f2i.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                }
            }
            r69Var2 = r69Var;
            r69Var2.setText(md6.G(J1.voters, "PollVotesCount", new Object[0]));
            r69Var2.a.d(J1.recent_voters, false);
            r69Var2.setLayoutParams(f2i.o(-1, 48));
            int i42 = eve.C5;
            km9 W2 = eve.W(eve.u0(i42, this.c0), 12, 0);
            bwe M2 = fwe.M(i42);
            ave aveVar2 = this.c0;
            r69Var2.setBackground(W2);
            fwe.j(r69Var2, W2, null, M2, aveVar2);
            r69Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(r69Var2);
            View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            l8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            fwe.i(l8Var2, fwe.K(0.06f, i3), this.c0);
            i = -1;
            l8Var2.setLayoutParams(f2i.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, md6.M0(2131746687, null), false, this.c0).setOnClickListener(new pv2(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, md6.M0(2131743175, str), false, this.c0).setOnClickListener(new pv2(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            l8Var3.setTag(R.id.fit_width_tag, 1);
            fwe.i(l8Var3, fwe.K(f2, eve.y8), this.c0);
            l8Var3.setLayoutParams(f2i.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        pm.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        pm.i3(new nv2(this, (byte) 0), 200L);
        wm8 wm8Var = this.O;
        if (wm8Var != null) {
            wm8Var.animate().alpha(0.0f).translationY(pm.M(56.0f)).setDuration(150L).setInterpolator(q33.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(q33.f).start();
        }
        jq7.e().k(jq7.m1, 8);
    }

    public final void c() {
        j43 reactionsWindow;
        f31 f31Var = this.P;
        if (f31Var != null && (reactionsWindow = f31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            qm8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(pm.M(-12.0f)), q33.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final /* synthetic */ void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.t0(true, false);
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
        j25 j25Var = this.s;
        j25Var.b(bitmap2);
        mm0.d(j25Var, this.y);
        this.t.d();
        this.e0 = false;
        ey9 ey9Var = this.z;
        if (ey9Var != null) {
            ey9Var.invalidate();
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
                imageReceiver.t0(false, false);
                fu9.d(new i82(this, (byte) 11));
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
                        canvas.drawColor(eve.q1(this.M, eve.u0(eve.U6, this.c0)));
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
            wr5 wr5Var = this.q;
            int i2 = wr5Var.d;
            int i3 = wr5Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - pm.M(40.0f);
            } else {
                boolean z3 = this.S;
                ey9 ey9Var = this.z;
                min = (int) (z3 ? Math.min(ey9Var.getWidth(), this.z.getHeight() - i4) - pm.O(40.0f) : Math.min(ey9Var.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? pm.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += pm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, pm.M(70.0f));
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
                imageReceiver.g0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.g(canvas);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i5) / 2.0f;
                imageReceiver2.g0(f10, f10, f6, f6);
                imageReceiver2.g(canvas);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i5) / 2.0f;
                float f12 = i5;
                imageReceiver.g0(f11, f11, f12, f12);
                imageReceiver.g(canvas);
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
                RectF rectF = pm.P;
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
                int M = (int) (imageReceiver.T0.top - pm.M(((this.d / pm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - pm.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - pm.M(30.0f));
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
                    imageReceiver.e0(null);
                    pm.P3(this.w);
                    pm.h3(new nv2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    pm.Y3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, a89 a89Var, yv2 yv2Var, ave aveVar) {
        int i;
        this.l = yv2Var;
        if (yv2Var != null) {
            this.m = yv2Var.K();
            this.n = this.l.f0();
        }
        yv2 yv2Var2 = this.l;
        if ((yv2Var2 == null || yv2Var2.y()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = a89Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = a89Var.getChildAt(i2);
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
                        boolean z = childAt instanceof p0b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((p0b) childAt).a.D()) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof m0b) {
                            if (((m0b) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof ew2) {
                                ew2 ew2Var = (ew2) childAt;
                                if (ew2Var.a.m() != null) {
                                    byte b = ew2Var.T;
                                    if (b == 6) {
                                        imageReceiver.o0(0);
                                        i = 0;
                                    } else if (b == 2 && ew2Var.w) {
                                        imageReceiver.o0(pm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof qy3) {
                                imageReceiver.o0(0);
                            } else if (!(childAt instanceof o14) || ((o14) childAt).getSpan() == null) {
                                if ((childAt instanceof scb) && (((scb) childAt).b instanceof en)) {
                                    imageReceiver.o0(0);
                                }
                                i = -1;
                            } else {
                                imageReceiver.o0(0);
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            er6 er6Var = new er6((Object) this, (Object) a89Var, i, (Object) aveVar, (byte) 18);
                            this.j = er6Var;
                            pm.i3(er6Var, 200L);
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
    public final boolean i(MotionEvent motionEvent, a89 a89Var, Object obj, yv2 yv2Var, ave aveVar) {
        int i;
        int i2;
        yv2 yv2Var2;
        View view;
        View view2;
        dsb dsbVar;
        this.l = yv2Var;
        if (yv2Var != null) {
            this.m = yv2Var.K();
            this.n = this.l.f0();
        }
        yv2 yv2Var3 = this.l;
        if ((yv2Var3 == null || yv2Var3.y()) && (this.j != null || this.E)) {
            byte b = 2;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                pm.i3(new mu2(a89Var, obj, b), 150L);
                er6 er6Var = this.j;
                if (er6Var != null) {
                    pm.r(er6Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof p0b) {
                            ((p0b) view3).setScaled(false);
                        } else if (view3 instanceof m0b) {
                            ((m0b) view3).setScaled(false);
                        } else if (view3 instanceof ew2) {
                            ((ew2) view3).setScaled(false);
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
                            int childCount = a89Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = a89Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof p0b;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.o0(0);
                                        } else if (childAt instanceof m0b) {
                                            imageReceiver.o0(0);
                                        } else {
                                            if (childAt instanceof ew2) {
                                                ew2 ew2Var = (ew2) childAt;
                                                byte b2 = ew2Var.T;
                                                if (b2 == 6) {
                                                    imageReceiver.o0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && ew2Var.w) {
                                                    imageReceiver.o0(pm.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof qy3) {
                                                    imageReceiver.o0(0);
                                                } else if (!(childAt instanceof o14) || ((o14) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.o0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                yv2Var2 = this.l;
                                                if (yv2Var2 != null) {
                                                    yv2Var2.o0();
                                                }
                                                view = this.h;
                                                if (!(view instanceof p0b)) {
                                                    ((p0b) view).setScaled(false);
                                                } else if (view instanceof m0b) {
                                                    ((m0b) view).setScaled(false);
                                                } else if (view instanceof ew2) {
                                                    ((ew2) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                pm.W3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof p0b)) {
                                                    p0b p0bVar = (p0b) view2;
                                                    dsb sticker = p0bVar.getSticker();
                                                    o6a stickerPath = p0bVar.getStickerPath();
                                                    String W = n57.W(p0bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    yv2 yv2Var4 = this.l;
                                                    j(sticker, stickerPath, W, yv2Var4 != null ? yv2Var4.w1(false) : null, null, i, p0bVar.H, p0bVar.getParentObject(), aveVar, 0);
                                                    p0bVar.setScaled(true);
                                                } else if (view2 instanceof m0b) {
                                                    m0b m0bVar = (m0b) view2;
                                                    dsb sticker2 = m0bVar.getSticker();
                                                    String W2 = n57.W(m0bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    yv2 yv2Var5 = this.l;
                                                    j(sticker2, null, W2, yv2Var5 != null ? yv2Var5.w1(false) : null, null, i, false, m0bVar.getParentObject(), aveVar, 0);
                                                    m0bVar.setScaled(true);
                                                    this.i = m0bVar.h;
                                                } else if (view2 instanceof ew2) {
                                                    ew2 ew2Var2 = (ew2) view2;
                                                    dsb document = ew2Var2.getDocument();
                                                    yv2 yv2Var6 = this.l;
                                                    j(document, null, null, yv2Var6 != null ? yv2Var6.w1(true) : null, ew2Var2.getBotInlineResult(), i, false, ew2Var2.getBotInlineResult() != null ? ew2Var2.getInlineBot() : ew2Var2.getParentObject(), aveVar, 0);
                                                    if (i != 1 || this.m) {
                                                        ew2Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof qy3) {
                                                    dsb document2 = ((qy3) view2).getDocument();
                                                    if (document2 != null) {
                                                        j(document2, null, n57.W(document2, null, Integer.valueOf(this.r)), null, null, i, false, null, aveVar, 0);
                                                    }
                                                } else if (view2 instanceof o14) {
                                                    pn span = ((o14) view2).getSpan();
                                                    if (span != null) {
                                                        dsb dsbVar2 = span.document;
                                                        if (dsbVar2 == null) {
                                                            dsbVar2 = en.e(this.r, span.getDocumentId());
                                                        }
                                                        dsbVar = dsbVar2;
                                                    } else {
                                                        dsbVar = null;
                                                    }
                                                    if (dsbVar != null) {
                                                        j(dsbVar, null, n57.W(dsbVar, null, Integer.valueOf(this.r)), null, null, i, false, null, aveVar, 0);
                                                    }
                                                } else if (view2 instanceof scb) {
                                                    Drawable drawable = ((scb) view2).b;
                                                    dsb dsbVar3 = drawable instanceof en ? ((en) drawable).e : null;
                                                    if (dsbVar3 != null) {
                                                        j(dsbVar3, null, n57.W(dsbVar3, null, Integer.valueOf(this.r)), null, null, i, false, null, aveVar, 0);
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
                                            yv2Var2 = this.l;
                                            if (yv2Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof p0b)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            pm.W3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof p0b)) {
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
                                } else if (f < (-pm.M(60.0f))) {
                                    this.d = -pm.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = pm.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-pm.M(55.0f))) {
                                    o1 o1Var = this.U;
                                    pm.r(o1Var);
                                    o1Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        pm.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > pm.M(10.0f)) {
                        pm.r(this.j);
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
    public final void j(dsb dsbVar, o6a o6aVar, String str, String str2, ghb ghbVar, int i, boolean z, Object obj, ave aveVar, int i2) {
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        ?? r14;
        a5c a5cVar;
        ImageReceiver imageReceiver4;
        ImageReceiver imageReceiver5;
        String str3;
        int i3;
        boolean z2;
        if (this.w == null || this.y == null) {
            return;
        }
        this.c0 = aveVar;
        this.p = z;
        this.G = null;
        this.u.setColor((pm.B(eve.u0(eve.X5, aveVar)) > 0.721f ? 1 : (pm.B(eve.u0(eve.X5, aveVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.r1 = null;
        ImageReceiver imageReceiver7 = this.B;
        o1 o1Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (dsbVar == null && o6aVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(pm.M(24.0f));
            }
            imageReceiver.f();
            this.S = false;
            if (dsbVar != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= dsbVar.attributes.size()) {
                        a5cVar = null;
                        break;
                    }
                    esb esbVar = dsbVar.attributes.get(i4);
                    int i5 = i4;
                    if ((esbVar instanceof msb) && (a5cVar = esbVar.stickerset) != null) {
                        break;
                    } else {
                        i4 = i5 + 1;
                    }
                }
                if (str != null) {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                    this.G = new StaticLayout(pm.L2(TextUtils.ellipsize(lw3.m(str, f0.getFontMetricsInt(), false, null, 0), f0, pm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (a5cVar != null || i == 2) {
                    pm.r(o1Var);
                    str3 = "…";
                    pm.i3(o1Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                jpd o0 = ut6.e0(this.r).o0(a5cVar, true);
                if (o0 != null && o0.documents.isEmpty()) {
                    a5cVar = null;
                }
                this.a0 = a5cVar;
                qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
                if (n57.c5(dsbVar)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.X(vo5.b(dsbVar), null, vo5.c(y, dsbVar), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Z(vo5.b(dsbVar), null, vo5.c(y, dsbVar), null, "webp", this.a0, 1);
                    if (n57.k4(dsbVar)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.Z(vo5.d(n57.K1(dsbVar), dsbVar), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (n57.P4(dsbVar)) {
                            imageReceiver6.r1 = eve.m0(aveVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= dsbVar.attributes.size()) {
                                    break;
                                }
                                esb esbVar2 = dsbVar.attributes.get(i6);
                                if ((esbVar2 instanceof msb) && !TextUtils.isEmpty(esbVar2.alt)) {
                                    this.G = new StaticLayout(pm.L2(TextUtils.ellipsize(lw3.m(esbVar2.alt, f0.getFontMetricsInt(), false, null, 0), f0, pm.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (n57.P4(dsbVar)) {
                }
                if (this.G == null) {
                }
            } else if (o6aVar != null) {
                imageReceiver6.c0(o6aVar.a, null, null, o6aVar.e ? "tgs" : null, 0L);
                if (o6aVar.g != null) {
                    if (this.C == null) {
                        d18 d18Var = new d18(this.z.getContext());
                        this.C = d18Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(d18Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(o6aVar.g.H, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(pm.L2(TextUtils.ellipsize(lw3.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, pm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                pm.r(o1Var);
                pm.i3(o1Var, i2 > 0 ? i2 : 1300L);
                if (imageReceiver3.x() == null) {
                    i3 = 0;
                    imageReceiver3.x().I(0);
                } else {
                    i3 = 0;
                }
                if (this.S && imageReceiver2.x() != null) {
                    imageReceiver2.x().I(i3);
                }
                this.V = i;
                this.W = dsbVar;
                this.X = o6aVar;
                this.Y = str2;
                this.Z = ghbVar;
                this.b0 = obj;
                this.c0 = aveVar;
                this.z.invalidate();
                if (this.E) {
                    pm.h2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        xc4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    jq7.e().k(jq7.l1, 8);
                    return;
                }
                return;
            }
        } else {
            if (dsbVar != null) {
                qnc y2 = sc4.y(dsbVar.thumbs, 90, false, null, false);
                hbd N0 = n57.N0(dsbVar);
                vo5 b = vo5.b(dsbVar);
                b.p = (byte) 2;
                if (N0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.W(b, null, vo5.d(N0, dsbVar), null, vo5.c(y2, dsbVar), "90_90_b", null, dsbVar.size, null, "gif" + dsbVar, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.X(b, null, vo5.c(y2, dsbVar), "90_90_b", null, dsbVar.size, null, "gif" + dsbVar, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (ghbVar == null || ghbVar.content == null) {
                    return;
                }
                scd scdVar = ghbVar.thumb;
                if ((scdVar instanceof tcd) && "video/mp4".equals(scdVar.mime_type)) {
                    imageReceiver6.W(vo5.p(k6g.c(ghbVar.content)), null, vo5.p(k6g.c(ghbVar.thumb)), null, vo5.p(k6g.c(ghbVar.thumb)), "90_90_b", null, ghbVar.content.size, null, "gif" + ghbVar, 1);
                } else {
                    imageReceiver6.X(vo5.p(k6g.c(ghbVar.content)), null, vo5.p(k6g.c(ghbVar.thumb)), "90_90_b", null, ghbVar.content.size, null, "gif" + ghbVar, 1);
                }
            }
            pm.r(o1Var);
            pm.i3(o1Var, 2000L);
        }
        imageReceiver2 = imageReceiver;
        imageReceiver3 = imageReceiver6;
        if (imageReceiver3.x() == null) {
        }
        if (this.S) {
            imageReceiver2.x().I(i3);
        }
        this.V = i;
        this.W = dsbVar;
        this.X = o6aVar;
        this.Y = str2;
        this.Z = ghbVar;
        this.b0 = obj;
        this.c0 = aveVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        er6 er6Var = this.j;
        if (er6Var != null) {
            pm.r(er6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof p0b) {
                ((p0b) view).setScaled(false);
            } else if (view instanceof m0b) {
                ((m0b) view).setScaled(false);
            } else if (view instanceof ew2) {
                ((ew2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(yv2 yv2Var) {
        this.l = yv2Var;
        if (yv2Var != null) {
            this.m = yv2Var.K();
            this.n = this.l.f0();
        }
    }

    public final void m(Activity activity) {
        int i = yhf.w0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(R.drawable.preview_arrow);
        this.y = new ke((byte) 17, (Context) activity, (Object) this);
        vrf vrfVar = new vrf(this.y);
        ke keVar = this.y;
        bn0 bn0Var = this.t;
        bn0Var.h = vrfVar;
        bn0Var.i = keVar;
        bn0Var.g = new l99(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ke keVar2 = this.y;
        ov2 ov2Var = new ov2(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(keVar2, ov2Var);
        ey9 ey9Var = new ey9(this, activity);
        this.z = ey9Var;
        ey9Var.setFocusable(false);
        this.y.addView(this.z, f2i.e(-1, -1, 51));
        this.z.setOnTouchListener(new d7(this, (byte) 3));
        rd7.w1(this.r);
        this.I = rd7.f1().getInt("kbd_height", pm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        pm.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.n0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof p0b)) {
            return false;
        }
        Activity X = pm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        p0b p0bVar = (p0b) view;
        View view2 = this.h;
        if (view2 instanceof p0b) {
            ((p0b) view2).setScaled(false);
        } else if (view2 instanceof m0b) {
            ((m0b) view2).setScaled(false);
        } else if (view2 instanceof ew2) {
            ((ew2) view2).setScaled(false);
        }
        this.h = p0bVar;
        dsb sticker = p0bVar.getSticker();
        o6a stickerPath = p0bVar.getStickerPath();
        String W = n57.W(p0bVar.getSticker(), null, Integer.valueOf(this.r));
        yv2 yv2Var = this.l;
        j(sticker, stickerPath, W, yv2Var != null ? yv2Var.w1(false) : null, null, 0, p0bVar.H, p0bVar.getParentObject(), this.c0, 0);
        o1 o1Var = this.U;
        pm.r(o1Var);
        pm.i3(o1Var, 16L);
        p0bVar.setScaled(true);
        return true;
    }
}
