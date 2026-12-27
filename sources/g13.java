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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g13 {
    public static TextPaint f0;
    public static volatile g13 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public fd8 C;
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
    public m09 O;
    public x41 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final c13 U;
    public int V;
    public TLRPC.Document W;
    public qoa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public bqd c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public z17 j;
    public o8 k;
    public e13 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final za5 s;
    public final go0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public me y;
    public qfa z;
    public float e = 0.0f;
    public r26 q = r26.e;

    public g13() {
        za5 za5Var = new za5();
        this.s = za5Var;
        this.t = new go0(za5Var, za5Var, za5Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = an.M(200.0f);
        this.N = new Paint(1);
        this.U = new c13(this);
    }

    public static g13 e() {
        g13 g13Var;
        g13 g13Var2 = g0;
        if (g13Var2 != null) {
            return g13Var2;
        }
        synchronized (PhotoViewer.class) {
            g13Var = g0;
            if (g13Var == null) {
                g13Var = new g13();
                g0 = g13Var;
            }
        }
        return g13Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        fm9 fm9Var;
        String str2;
        fm9 fm9Var2;
        e13 e13Var = this.l;
        if (e13Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll e = e13Var.e();
        TLRPC.PollAnswer h = this.l.h();
        if (e == null || e.poll == null || h == null) {
            return false;
        }
        TLRPC.PollAnswerVoters I1 = hh7.I1(e, h.option);
        boolean z = I1 != null && I1.voters > 0 && hh7.A(e);
        boolean z2 = (hh7.i5(e) || e.poll.closed || this.l.d()) ? false : true;
        boolean z3 = !z2 && hh7.E(e);
        if (z) {
            fm9 fm9Var3 = new fm9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            w66 w66Var = new w66(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = w66Var.I;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = fqd.y8;
            w66Var.W(fqd.q1(0.06f, fqd.u0(i3, this.c0)));
            jo0 k = d0g.k(this.c0);
            if (view != null) {
                fm9Var = fm9Var3;
                str2 = null;
                eo0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                fm9Var = fm9Var3;
                str2 = null;
            }
            w66Var.b(R.drawable.ic_ab_back, oo6.M0(2131753710, str2), new u03(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            w66Var.k();
            hh7 D = this.l.D();
            Activity activity = this.w;
            if ((activity instanceof LaunchActivity) && D != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.O() == null || launchActivity.O().getLastFragment() == null) ? null : launchActivity.O().getLastFragment();
                if (lastFragment != null) {
                    qce a = fm9Var.a(lastFragment, hh7.E0(D.k), D.i1(), h.option, I1.voters, new ow1(this, lastFragment, (byte) 13));
                    fm9Var2 = fm9Var;
                    w66Var.q(a);
                    fm9Var2.setText(oo6.G(I1.voters, "PollVotesCount", new Object[0]));
                    fm9Var2.a.d(I1.recent_voters, false);
                    fm9Var2.setLayoutParams(hyg.o(-1, 48));
                    int i4 = fqd.C5;
                    f3a W = fqd.W(fqd.u0(i4, this.c0), 12, 0);
                    drd M = hrd.M(i4);
                    bqd bqdVar = this.c0;
                    fm9Var2.setBackground(W);
                    hrd.j(fm9Var2, W, null, M, bqdVar);
                    fm9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(fm9Var2);
                    View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    hrd.i(l8Var, hrd.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var.setLayoutParams(hyg.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                }
            }
            fm9Var2 = fm9Var;
            fm9Var2.setText(oo6.G(I1.voters, "PollVotesCount", new Object[0]));
            fm9Var2.a.d(I1.recent_voters, false);
            fm9Var2.setLayoutParams(hyg.o(-1, 48));
            int i42 = fqd.C5;
            f3a W2 = fqd.W(fqd.u0(i42, this.c0), 12, 0);
            drd M2 = hrd.M(i42);
            bqd bqdVar2 = this.c0;
            fm9Var2.setBackground(W2);
            hrd.j(fm9Var2, W2, null, M2, bqdVar2);
            fm9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(fm9Var2);
            View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            l8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            hrd.i(l8Var2, hrd.K(0.06f, i3), this.c0);
            i = -1;
            l8Var2.setLayoutParams(hyg.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, oo6.M0(2131746720, null), false, this.c0).setOnClickListener(new t03(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, oo6.M0(2131743273, str), false, this.c0).setOnClickListener(new t03(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            l8Var3.setTag(R.id.fit_width_tag, 1);
            hrd.i(l8Var3, hrd.K(f2, fqd.y8), this.c0);
            l8Var3.setLayoutParams(hyg.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        an.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        an.i3(new r03(this, (byte) 0), 200L);
        m09 m09Var = this.O;
        if (m09Var != null) {
            m09Var.animate().alpha(0.0f).translationY(an.M(56.0f)).setDuration(150L).setInterpolator(c93.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(c93.f).start();
        }
        q28.e().k(q28.m1, 8);
    }

    public final void c() {
        w93 reactionsWindow;
        x41 x41Var = this.P;
        if (x41Var != null && (reactionsWindow = x41Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            g09.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(an.M(-12.0f)), c93.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final /* synthetic */ void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.u0(true, false);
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
        za5 za5Var = this.s;
        za5Var.b(bitmap2);
        rn0.d(za5Var, this.y);
        this.t.d();
        this.e0 = false;
        qfa qfaVar = this.z;
        if (qfaVar != null) {
            qfaVar.invalidate();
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
                imageReceiver.u0(false, false);
                jba.d(new gc2(this, (byte) 11));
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
                        canvas.drawColor(fqd.q1(this.M, fqd.u0(fqd.U6, this.c0)));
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
            r26 r26Var = this.q;
            int i2 = r26Var.d;
            int i3 = r26Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - an.M(40.0f);
            } else {
                boolean z3 = this.S;
                qfa qfaVar = this.z;
                min = (int) (z3 ? Math.min(qfaVar.getWidth(), this.z.getHeight() - i4) - an.O(40.0f) : Math.min(qfaVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? an.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += an.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, an.M(70.0f));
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
                imageReceiver.h0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.g(canvas);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i5) / 2.0f;
                imageReceiver2.h0(f10, f10, f6, f6);
                imageReceiver2.g(canvas);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i5) / 2.0f;
                float f12 = i5;
                imageReceiver.h0(f11, f11, f12, f12);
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
                RectF rectF = an.P;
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
                int M = (int) (imageReceiver.T0.top - an.M(((this.d / an.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - an.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - an.M(30.0f));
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
                    imageReceiver.f0(null);
                    an.P3(this.w);
                    an.h3(new r03(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    an.Y3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, pn9 pn9Var, e13 e13Var, bqd bqdVar) {
        int i;
        this.l = e13Var;
        if (e13Var != null) {
            this.m = e13Var.m();
            this.n = this.l.s();
        }
        e13 e13Var2 = this.l;
        if ((e13Var2 == null || e13Var2.k()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = pn9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = pn9Var.getChildAt(i2);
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
                        boolean z = childAt instanceof glb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((glb) childAt).a.D()) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof dlb) {
                            if (((dlb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof k13) {
                                k13 k13Var = (k13) childAt;
                                if (k13Var.a.m() != null) {
                                    byte b = k13Var.T;
                                    if (b == 6) {
                                        imageReceiver.p0(0);
                                        i = 0;
                                    } else if (b == 2 && k13Var.w) {
                                        imageReceiver.p0(an.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof a54) {
                                imageReceiver.p0(0);
                            } else if (!(childAt instanceof r84) || ((r84) childAt).getSpan() == null) {
                                if ((childAt instanceof uxb) && (((uxb) childAt).b instanceof pn)) {
                                    imageReceiver.p0(0);
                                }
                                i = -1;
                            } else {
                                imageReceiver.p0(0);
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            z17 z17Var = new z17((Object) this, (Object) pn9Var, i, (Object) bqdVar, (byte) 18);
                            this.j = z17Var;
                            an.i3(z17Var, 200L);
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
    public final boolean i(MotionEvent motionEvent, pn9 pn9Var, Object obj, e13 e13Var, bqd bqdVar) {
        int i;
        int i2;
        e13 e13Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = e13Var;
        if (e13Var != null) {
            this.m = e13Var.m();
            this.n = this.l.s();
        }
        e13 e13Var3 = this.l;
        if ((e13Var3 == null || e13Var3.k()) && (this.j != null || this.E)) {
            byte b = 2;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                an.i3(new rz2(pn9Var, obj, b), 150L);
                z17 z17Var = this.j;
                if (z17Var != null) {
                    an.r(z17Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof glb) {
                            ((glb) view3).setScaled(false);
                        } else if (view3 instanceof dlb) {
                            ((dlb) view3).setScaled(false);
                        } else if (view3 instanceof k13) {
                            ((k13) view3).setScaled(false);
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
                            int childCount = pn9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = pn9Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof glb;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.p0(0);
                                        } else if (childAt instanceof dlb) {
                                            imageReceiver.p0(0);
                                        } else {
                                            if (childAt instanceof k13) {
                                                k13 k13Var = (k13) childAt;
                                                byte b2 = k13Var.T;
                                                if (b2 == 6) {
                                                    imageReceiver.p0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && k13Var.w) {
                                                    imageReceiver.p0(an.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof a54) {
                                                    imageReceiver.p0(0);
                                                } else if (!(childAt instanceof r84) || ((r84) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.p0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                e13Var2 = this.l;
                                                if (e13Var2 != null) {
                                                    e13Var2.w();
                                                }
                                                view = this.h;
                                                if (!(view instanceof glb)) {
                                                    ((glb) view).setScaled(false);
                                                } else if (view instanceof dlb) {
                                                    ((dlb) view).setScaled(false);
                                                } else if (view instanceof k13) {
                                                    ((k13) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                an.W3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof glb)) {
                                                    glb glbVar = (glb) view2;
                                                    TLRPC.Document sticker = glbVar.getSticker();
                                                    qoa stickerPath = glbVar.getStickerPath();
                                                    String W = hh7.W(glbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    e13 e13Var4 = this.l;
                                                    j(sticker, stickerPath, W, e13Var4 != null ? e13Var4.J(false) : null, null, i, glbVar.H, glbVar.getParentObject(), bqdVar, 0);
                                                    glbVar.setScaled(true);
                                                } else if (view2 instanceof dlb) {
                                                    dlb dlbVar = (dlb) view2;
                                                    TLRPC.Document sticker2 = dlbVar.getSticker();
                                                    String W2 = hh7.W(dlbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    e13 e13Var5 = this.l;
                                                    j(sticker2, null, W2, e13Var5 != null ? e13Var5.J(false) : null, null, i, false, dlbVar.getParentObject(), bqdVar, 0);
                                                    dlbVar.setScaled(true);
                                                    this.i = dlbVar.h;
                                                } else if (view2 instanceof k13) {
                                                    k13 k13Var2 = (k13) view2;
                                                    TLRPC.Document document2 = k13Var2.getDocument();
                                                    e13 e13Var6 = this.l;
                                                    j(document2, null, null, e13Var6 != null ? e13Var6.J(true) : null, k13Var2.getBotInlineResult(), i, false, k13Var2.getBotInlineResult() != null ? k13Var2.getInlineBot() : k13Var2.getParentObject(), bqdVar, 0);
                                                    if (i != 1 || this.m) {
                                                        k13Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof a54) {
                                                    TLRPC.Document document3 = ((a54) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, hh7.W(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, bqdVar, 0);
                                                    }
                                                } else if (view2 instanceof r84) {
                                                    ao span = ((r84) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = pn.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, hh7.W(document, null, Integer.valueOf(this.r)), null, null, i, false, null, bqdVar, 0);
                                                    }
                                                } else if (view2 instanceof uxb) {
                                                    Drawable drawable = ((uxb) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof pn ? ((pn) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, hh7.W(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, bqdVar, 0);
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
                                            e13Var2 = this.l;
                                            if (e13Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof glb)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            an.W3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof glb)) {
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
                                } else if (f < (-an.M(60.0f))) {
                                    this.d = -an.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = an.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-an.M(55.0f))) {
                                    c13 c13Var = this.U;
                                    an.r(c13Var);
                                    c13Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        an.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > an.M(10.0f)) {
                        an.r(this.j);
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
    public final void j(TLRPC.Document document, qoa qoaVar, String str, String str2, TLRPC.BotInlineResult botInlineResult, int i, boolean z, Object obj, bqd bqdVar, int i2) {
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
        this.c0 = bqdVar;
        this.p = z;
        this.G = null;
        this.u.setColor((an.B(fqd.u0(fqd.X5, bqdVar)) > 0.721f ? 1 : (an.B(fqd.u0(fqd.X5, bqdVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.r1 = null;
        ImageReceiver imageReceiver7 = this.B;
        c13 c13Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && qoaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(an.M(24.0f));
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
                    this.G = new StaticLayout(an.L2(TextUtils.ellipsize(o24.m(str, f0.getFontMetricsInt(), false, null, 0), f0, an.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, an.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (inputStickerSet != null || i == 2) {
                    an.r(c13Var);
                    str3 = "…";
                    an.i3(c13Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet o0 = c57.e0(this.r).o0(inputStickerSet, true);
                if (o0 != null && o0.documents.isEmpty()) {
                    inputStickerSet = null;
                }
                this.a0 = inputStickerSet;
                TLRPC.PhotoSize y = gk4.y(document.thumbs, 90, false, null, false);
                if (hh7.a5(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Y(mz5.b(document), null, mz5.c(y, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.a0(mz5.b(document), null, mz5.c(y, document), null, "webp", this.a0, 1);
                    if (hh7.i4(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.a0(mz5.d(hh7.J1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (hh7.N4(document)) {
                            imageReceiver6.r1 = fqd.m0(bqdVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i6);
                                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) && !TextUtils.isEmpty(documentAttribute2.alt)) {
                                    this.G = new StaticLayout(an.L2(TextUtils.ellipsize(o24.m(documentAttribute2.alt, f0.getFontMetricsInt(), false, null, 0), f0, an.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, an.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (hh7.N4(document)) {
                }
                if (this.G == null) {
                }
            } else if (qoaVar != null) {
                imageReceiver6.d0(qoaVar.a, null, null, qoaVar.e ? "tgs" : null, 0L);
                if (qoaVar.g != null) {
                    if (this.C == null) {
                        fd8 fd8Var = new fd8(this.z.getContext());
                        this.C = fd8Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(fd8Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(qoaVar.g.H, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(an.L2(TextUtils.ellipsize(o24.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, an.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, an.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                an.r(c13Var);
                an.i3(c13Var, i2 > 0 ? i2 : 1300L);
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
                this.W = document;
                this.X = qoaVar;
                this.Y = str2;
                this.Z = botInlineResult;
                this.b0 = obj;
                this.c0 = bqdVar;
                this.z.invalidate();
                if (this.E) {
                    an.h2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        lk4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    q28.e().k(q28.l1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize y2 = gk4.y(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize N0 = hh7.N0(document);
                mz5 b = mz5.b(document);
                b.p = (byte) 2;
                if (N0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.X(b, null, mz5.d(N0, document), null, mz5.c(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Y(b, null, mz5.c(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (botInlineResult == null || botInlineResult.content == null) {
                    return;
                }
                TLRPC.WebDocument webDocument = botInlineResult.thumb;
                if ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) {
                    imageReceiver6.X(mz5.p(b3f.c(botInlineResult.content)), null, mz5.p(b3f.c(botInlineResult.thumb)), null, mz5.p(b3f.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                } else {
                    imageReceiver6.Y(mz5.p(b3f.c(botInlineResult.content)), null, mz5.p(b3f.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                }
            }
            an.r(c13Var);
            an.i3(c13Var, 2000L);
        }
        imageReceiver2 = imageReceiver;
        imageReceiver3 = imageReceiver6;
        if (imageReceiver3.x() == null) {
        }
        if (this.S) {
            imageReceiver2.x().I(i3);
        }
        this.V = i;
        this.W = document;
        this.X = qoaVar;
        this.Y = str2;
        this.Z = botInlineResult;
        this.b0 = obj;
        this.c0 = bqdVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        z17 z17Var = this.j;
        if (z17Var != null) {
            an.r(z17Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof glb) {
                ((glb) view).setScaled(false);
            } else if (view instanceof dlb) {
                ((dlb) view).setScaled(false);
            } else if (view instanceof k13) {
                ((k13) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(e13 e13Var) {
        this.l = e13Var;
        if (e13Var != null) {
            this.m = e13Var.m();
            this.n = this.l.s();
        }
    }

    public final void m(Activity activity) {
        int i = aee.w0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(R.drawable.preview_arrow);
        this.y = new me((byte) 16, (Context) activity, (Object) this);
        tne tneVar = new tne(this.y);
        me meVar = this.y;
        go0 go0Var = this.t;
        go0Var.h = tneVar;
        go0Var.i = meVar;
        go0Var.g = new cp9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        me meVar2 = this.y;
        s03 s03Var = new s03(this);
        WeakHashMap weakHashMap = dme.a;
        vle.i(meVar2, s03Var);
        qfa qfaVar = new qfa(this, activity);
        this.z = qfaVar;
        qfaVar.setFocusable(false);
        this.y.addView(this.z, hyg.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        wp7.w1(this.r);
        this.I = wp7.f1().getInt("kbd_height", an.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        an.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.o0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof glb)) {
            return false;
        }
        Activity X = an.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        glb glbVar = (glb) view;
        View view2 = this.h;
        if (view2 instanceof glb) {
            ((glb) view2).setScaled(false);
        } else if (view2 instanceof dlb) {
            ((dlb) view2).setScaled(false);
        } else if (view2 instanceof k13) {
            ((k13) view2).setScaled(false);
        }
        this.h = glbVar;
        TLRPC.Document sticker = glbVar.getSticker();
        qoa stickerPath = glbVar.getStickerPath();
        String W = hh7.W(glbVar.getSticker(), null, Integer.valueOf(this.r));
        e13 e13Var = this.l;
        j(sticker, stickerPath, W, e13Var != null ? e13Var.J(false) : null, null, 0, glbVar.H, glbVar.getParentObject(), this.c0, 0);
        c13 c13Var = this.U;
        an.r(c13Var);
        an.i3(c13Var, 16L);
        glbVar.setScaled(true);
        return true;
    }
}
