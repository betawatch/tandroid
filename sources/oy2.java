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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oy2 {
    public static TextPaint f0;
    public static volatile oy2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public d88 C;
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
    public tu8 O;
    public w31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ly2 U;
    public int V;
    public TLRPC.Document W;
    public hha X;
    public String Y;
    public ntb Z;
    public int a;
    public oac a0;
    public int b;
    public Object b0;
    public float c;
    public ule c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public ww6 j;
    public m8 k;
    public my2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final z65 s;
    public final kn0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ie y;
    public p8a z;
    public float e = 0.0f;
    public ex5 q = ex5.e;

    public oy2() {
        z65 z65Var = new z65();
        this.s = z65Var;
        this.t = new kn0(z65Var, z65Var, z65Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = nm.M(200.0f);
        this.N = new Paint(1);
        this.U = new ly2(this);
    }

    public static oy2 e() {
        oy2 oy2Var;
        oy2 oy2Var2 = g0;
        if (oy2Var2 != null) {
            return oy2Var2;
        }
        synchronized (PhotoViewer.class) {
            oy2Var = g0;
            if (oy2Var == null) {
                oy2Var = new oy2();
                g0 = oy2Var;
            }
        }
        return oy2Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        sf9 sf9Var;
        String str2;
        sf9 sf9Var2;
        my2 my2Var = this.l;
        if (my2Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll g = my2Var.g();
        TLRPC.PollAnswer o = this.l.o();
        if (g == null || g.poll == null || o == null) {
            return false;
        }
        hmc J1 = dc7.J1(g, o.option);
        boolean z = J1 != null && J1.voters > 0 && dc7.A(g);
        boolean z2 = (dc7.k5(g) || g.poll.closed || this.l.e()) ? false : true;
        boolean z3 = !z2 && dc7.E(g);
        if (z) {
            sf9 sf9Var3 = new sf9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            h16 h16Var = new h16(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = h16Var.I;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = yle.y8;
            h16Var.W(yle.q1(0.06f, yle.u0(i3, this.c0)));
            nn0 k = awg.k(this.c0);
            if (view != null) {
                sf9Var = sf9Var3;
                str2 = null;
                in0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                sf9Var = sf9Var3;
                str2 = null;
            }
            h16Var.b(R.drawable.ic_ab_back, fj6.M0(2131753710, str2), new dy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            h16Var.k();
            dc7 z0 = this.l.z0();
            Activity activity = this.w;
            byte b2 = 12;
            if ((activity instanceof LaunchActivity) && z0 != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.O() == null || launchActivity.O().getLastFragment() == null) ? null : launchActivity.O().getLastFragment();
                if (lastFragment != null) {
                    l8f a = sf9Var.a(lastFragment, dc7.E0(z0.k), z0.j1(), o.option, J1.voters, new ox1(this, lastFragment, b2));
                    sf9Var2 = sf9Var;
                    h16Var.q(a);
                    sf9Var2.setText(fj6.G(J1.voters, "PollVotesCount", new Object[0]));
                    sf9Var2.a.d(J1.recent_voters, false);
                    sf9Var2.setLayoutParams(euh.o(-1, 48));
                    int i4 = yle.C5;
                    qw9 W = yle.W(yle.u0(i4, this.c0), 12, 0);
                    wme M = ane.M(i4);
                    ule uleVar = this.c0;
                    sf9Var2.setBackground(W);
                    ane.j(sf9Var2, W, null, M, uleVar);
                    sf9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(sf9Var2);
                    View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    ane.i(j8Var, ane.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var.setLayoutParams(euh.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                }
            }
            sf9Var2 = sf9Var;
            sf9Var2.setText(fj6.G(J1.voters, "PollVotesCount", new Object[0]));
            sf9Var2.a.d(J1.recent_voters, false);
            sf9Var2.setLayoutParams(euh.o(-1, 48));
            int i42 = yle.C5;
            qw9 W2 = yle.W(yle.u0(i42, this.c0), 12, 0);
            wme M2 = ane.M(i42);
            ule uleVar2 = this.c0;
            sf9Var2.setBackground(W2);
            ane.j(sf9Var2, W2, null, M2, uleVar2);
            sf9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(sf9Var2);
            View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            j8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            ane.i(j8Var2, ane.K(0.06f, i3), this.c0);
            i = -1;
            j8Var2.setLayoutParams(euh.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, fj6.M0(2131746687, null), false, this.c0).setOnClickListener(new cy2(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, fj6.M0(2131743239, str), false, this.c0).setOnClickListener(new cy2(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            j8Var3.setTag(R.id.fit_width_tag, 1);
            ane.i(j8Var3, ane.K(f2, yle.y8), this.c0);
            j8Var3.setLayoutParams(euh.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(j8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        nm.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        nm.i3(new ay2(this, (byte) 0), 200L);
        tu8 tu8Var = this.O;
        if (tu8Var != null) {
            tu8Var.animate().alpha(0.0f).translationY(nm.M(56.0f)).setDuration(150L).setInterpolator(i63.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(i63.f).start();
        }
        ex7.e().k(ex7.m1, 8);
    }

    public final void c() {
        c73 reactionsWindow;
        w31 w31Var = this.P;
        if (w31Var != null && (reactionsWindow = w31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            nu8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(nm.M(-12.0f)), i63.h, 320L);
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
        z65 z65Var = this.s;
        z65Var.b(bitmap2);
        vm0.d(z65Var, this.y);
        this.t.d();
        this.e0 = false;
        p8a p8aVar = this.z;
        if (p8aVar != null) {
            p8aVar.invalidate();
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
                l4a.d(new ga2(this, (byte) 11));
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
                        canvas.drawColor(yle.q1(this.M, yle.u0(yle.U6, this.c0)));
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
            ex5 ex5Var = this.q;
            int i2 = ex5Var.d;
            int i3 = ex5Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - nm.M(40.0f);
            } else {
                boolean z3 = this.S;
                p8a p8aVar = this.z;
                min = (int) (z3 ? Math.min(p8aVar.getWidth(), this.z.getHeight() - i4) - nm.O(40.0f) : Math.min(p8aVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? nm.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += nm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, nm.M(70.0f));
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
                RectF rectF = nm.P;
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
                int M = (int) (imageReceiver.T0.top - nm.M(((this.d / nm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - nm.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - nm.M(30.0f));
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
                    nm.P3(this.w);
                    nm.h3(new ay2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    nm.Y3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, ch9 ch9Var, my2 my2Var, ule uleVar) {
        int i;
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.s();
            this.n = this.l.G();
        }
        my2 my2Var2 = this.l;
        if ((my2Var2 == null || my2Var2.q()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = ch9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = ch9Var.getChildAt(i2);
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
                        boolean z = childAt instanceof qcb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((qcb) childAt).a.D()) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof ncb) {
                            if (((ncb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof sy2) {
                                sy2 sy2Var = (sy2) childAt;
                                if (sy2Var.a.m() != null) {
                                    byte b = sy2Var.T;
                                    if (b == 6) {
                                        imageReceiver.o0(0);
                                        i = 0;
                                    } else if (b == 2 && sy2Var.w) {
                                        imageReceiver.o0(nm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof y14) {
                                imageReceiver.o0(0);
                            } else if (!(childAt instanceof e54) || ((e54) childAt).getSpan() == null) {
                                if ((childAt instanceof lpb) && (((lpb) childAt).b instanceof cn)) {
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
                            ww6 ww6Var = new ww6((Object) this, (Object) ch9Var, i, (Object) uleVar, (byte) 18);
                            this.j = ww6Var;
                            nm.i3(ww6Var, 200L);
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
    public final boolean i(MotionEvent motionEvent, ch9 ch9Var, Object obj, my2 my2Var, ule uleVar) {
        int i;
        int i2;
        my2 my2Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.s();
            this.n = this.l.G();
        }
        my2 my2Var3 = this.l;
        if ((my2Var3 == null || my2Var3.q()) && (this.j != null || this.E)) {
            byte b = 2;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                nm.i3(new zw2(ch9Var, obj, b), 150L);
                ww6 ww6Var = this.j;
                if (ww6Var != null) {
                    nm.r(ww6Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof qcb) {
                            ((qcb) view3).setScaled(false);
                        } else if (view3 instanceof ncb) {
                            ((ncb) view3).setScaled(false);
                        } else if (view3 instanceof sy2) {
                            ((sy2) view3).setScaled(false);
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
                            int childCount = ch9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = ch9Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof qcb;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.o0(0);
                                        } else if (childAt instanceof ncb) {
                                            imageReceiver.o0(0);
                                        } else {
                                            if (childAt instanceof sy2) {
                                                sy2 sy2Var = (sy2) childAt;
                                                byte b2 = sy2Var.T;
                                                if (b2 == 6) {
                                                    imageReceiver.o0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && sy2Var.w) {
                                                    imageReceiver.o0(nm.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof y14) {
                                                    imageReceiver.o0(0);
                                                } else if (!(childAt instanceof e54) || ((e54) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.o0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                my2Var2 = this.l;
                                                if (my2Var2 != null) {
                                                    my2Var2.U();
                                                }
                                                view = this.h;
                                                if (!(view instanceof qcb)) {
                                                    ((qcb) view).setScaled(false);
                                                } else if (view instanceof ncb) {
                                                    ((ncb) view).setScaled(false);
                                                } else if (view instanceof sy2) {
                                                    ((sy2) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                nm.W3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof qcb)) {
                                                    qcb qcbVar = (qcb) view2;
                                                    TLRPC.Document sticker = qcbVar.getSticker();
                                                    hha stickerPath = qcbVar.getStickerPath();
                                                    String W = dc7.W(qcbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    my2 my2Var4 = this.l;
                                                    j(sticker, stickerPath, W, my2Var4 != null ? my2Var4.Z0(false) : null, null, i, qcbVar.H, qcbVar.getParentObject(), uleVar, 0);
                                                    qcbVar.setScaled(true);
                                                } else if (view2 instanceof ncb) {
                                                    ncb ncbVar = (ncb) view2;
                                                    TLRPC.Document sticker2 = ncbVar.getSticker();
                                                    String W2 = dc7.W(ncbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    my2 my2Var5 = this.l;
                                                    j(sticker2, null, W2, my2Var5 != null ? my2Var5.Z0(false) : null, null, i, false, ncbVar.getParentObject(), uleVar, 0);
                                                    ncbVar.setScaled(true);
                                                    this.i = ncbVar.h;
                                                } else if (view2 instanceof sy2) {
                                                    sy2 sy2Var2 = (sy2) view2;
                                                    TLRPC.Document document2 = sy2Var2.getDocument();
                                                    my2 my2Var6 = this.l;
                                                    j(document2, null, null, my2Var6 != null ? my2Var6.Z0(true) : null, sy2Var2.getBotInlineResult(), i, false, sy2Var2.getBotInlineResult() != null ? sy2Var2.getInlineBot() : sy2Var2.getParentObject(), uleVar, 0);
                                                    if (i != 1 || this.m) {
                                                        sy2Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof y14) {
                                                    TLRPC.Document document3 = ((y14) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, dc7.W(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, uleVar, 0);
                                                    }
                                                } else if (view2 instanceof e54) {
                                                    nn span = ((e54) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = cn.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, dc7.W(document, null, Integer.valueOf(this.r)), null, null, i, false, null, uleVar, 0);
                                                    }
                                                } else if (view2 instanceof lpb) {
                                                    Drawable drawable = ((lpb) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof cn ? ((cn) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, dc7.W(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, uleVar, 0);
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
                                            my2Var2 = this.l;
                                            if (my2Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof qcb)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            nm.W3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof qcb)) {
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
                                } else if (f < (-nm.M(60.0f))) {
                                    this.d = -nm.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = nm.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-nm.M(55.0f))) {
                                    ly2 ly2Var = this.U;
                                    nm.r(ly2Var);
                                    ly2Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        nm.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > nm.M(10.0f)) {
                        nm.r(this.j);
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
    public final void j(TLRPC.Document document, hha hhaVar, String str, String str2, ntb ntbVar, int i, boolean z, Object obj, ule uleVar, int i2) {
        ImageReceiver imageReceiver;
        ImageReceiver imageReceiver2;
        ImageReceiver imageReceiver3;
        ?? r14;
        oac oacVar;
        ImageReceiver imageReceiver4;
        ImageReceiver imageReceiver5;
        String str3;
        int i3;
        boolean z2;
        if (this.w == null || this.y == null) {
            return;
        }
        this.c0 = uleVar;
        this.p = z;
        this.G = null;
        this.u.setColor((nm.B(yle.u0(yle.X5, uleVar)) > 0.721f ? 1 : (nm.B(yle.u0(yle.X5, uleVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.r1 = null;
        ImageReceiver imageReceiver7 = this.B;
        ly2 ly2Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && hhaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(nm.M(24.0f));
            }
            imageReceiver.f();
            this.S = false;
            if (document != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        oacVar = null;
                        break;
                    }
                    u0c u0cVar = document.attributes.get(i4);
                    int i5 = i4;
                    if ((u0cVar instanceof a1c) && (oacVar = u0cVar.stickerset) != null) {
                        break;
                    } else {
                        i4 = i5 + 1;
                    }
                }
                if (str != null) {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                    this.G = new StaticLayout(nm.L2(TextUtils.ellipsize(oz3.m(str, f0.getFontMetricsInt(), false, null, 0), f0, nm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, nm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (oacVar != null || i == 2) {
                    nm.r(ly2Var);
                    str3 = "…";
                    nm.i3(ly2Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet o0 = zz6.e0(this.r).o0(oacVar, true);
                if (o0 != null && o0.documents.isEmpty()) {
                    oacVar = null;
                }
                this.a0 = oacVar;
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                if (dc7.c5(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.X(au5.b(document), null, au5.c(y, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Z(au5.b(document), null, au5.c(y, document), null, "webp", this.a0, 1);
                    if (dc7.k4(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.Z(au5.d(dc7.K1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (dc7.P4(document)) {
                            imageReceiver6.r1 = yle.m0(uleVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                u0c u0cVar2 = document.attributes.get(i6);
                                if ((u0cVar2 instanceof a1c) && !TextUtils.isEmpty(u0cVar2.alt)) {
                                    this.G = new StaticLayout(nm.L2(TextUtils.ellipsize(oz3.m(u0cVar2.alt, f0.getFontMetricsInt(), false, null, 0), f0, nm.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, nm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (dc7.P4(document)) {
                }
                if (this.G == null) {
                }
            } else if (hhaVar != null) {
                imageReceiver6.c0(hhaVar.a, null, null, hhaVar.e ? "tgs" : null, 0L);
                if (hhaVar.g != null) {
                    if (this.C == null) {
                        d88 d88Var = new d88(this.z.getContext());
                        this.C = d88Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(d88Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(hhaVar.g.H, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(nm.L2(TextUtils.ellipsize(oz3.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, nm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, nm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                nm.r(ly2Var);
                nm.i3(ly2Var, i2 > 0 ? i2 : 1300L);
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
                this.X = hhaVar;
                this.Y = str2;
                this.Z = ntbVar;
                this.b0 = obj;
                this.c0 = uleVar;
                this.z.invalidate();
                if (this.E) {
                    nm.h2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        ug4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    ex7.e().k(ex7.l1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize y2 = pg4.y(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize N0 = dc7.N0(document);
                au5 b = au5.b(document);
                b.p = (byte) 2;
                if (N0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.W(b, null, au5.d(N0, document), null, au5.c(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.X(b, null, au5.c(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (ntbVar == null || ntbVar.content == null) {
                    return;
                }
                z4d z4dVar = ntbVar.thumb;
                if ((z4dVar instanceof a5d) && "video/mp4".equals(z4dVar.mime_type)) {
                    imageReceiver6.W(au5.p(wyf.c(ntbVar.content)), null, au5.p(wyf.c(ntbVar.thumb)), null, au5.p(wyf.c(ntbVar.thumb)), "90_90_b", null, ntbVar.content.size, null, "gif" + ntbVar, 1);
                } else {
                    imageReceiver6.X(au5.p(wyf.c(ntbVar.content)), null, au5.p(wyf.c(ntbVar.thumb)), "90_90_b", null, ntbVar.content.size, null, "gif" + ntbVar, 1);
                }
            }
            nm.r(ly2Var);
            nm.i3(ly2Var, 2000L);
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
        this.X = hhaVar;
        this.Y = str2;
        this.Z = ntbVar;
        this.b0 = obj;
        this.c0 = uleVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        ww6 ww6Var = this.j;
        if (ww6Var != null) {
            nm.r(ww6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof qcb) {
                ((qcb) view).setScaled(false);
            } else if (view instanceof ncb) {
                ((ncb) view).setScaled(false);
            } else if (view instanceof sy2) {
                ((sy2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(my2 my2Var) {
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.s();
            this.n = this.l.G();
        }
    }

    public final void m(Activity activity) {
        int i = t9f.w0;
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
        this.y = new ie((byte) 17, (Context) activity, (Object) this);
        tjf tjfVar = new tjf(this.y);
        ie ieVar = this.y;
        kn0 kn0Var = this.t;
        kn0Var.h = tjfVar;
        kn0Var.i = ieVar;
        kn0Var.g = new oi9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ie ieVar2 = this.y;
        by2 by2Var = new by2(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(ieVar2, by2Var);
        p8a p8aVar = new p8a(this, activity);
        this.z = p8aVar;
        p8aVar.setFocusable(false);
        this.y.addView(this.z, euh.e(-1, -1, 51));
        this.z.setOnTouchListener(new b7(this, (byte) 3));
        mk7.w1(this.r);
        this.I = mk7.f1().getInt("kbd_height", nm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        nm.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.n0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof qcb)) {
            return false;
        }
        Activity X = nm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        qcb qcbVar = (qcb) view;
        View view2 = this.h;
        if (view2 instanceof qcb) {
            ((qcb) view2).setScaled(false);
        } else if (view2 instanceof ncb) {
            ((ncb) view2).setScaled(false);
        } else if (view2 instanceof sy2) {
            ((sy2) view2).setScaled(false);
        }
        this.h = qcbVar;
        TLRPC.Document sticker = qcbVar.getSticker();
        hha stickerPath = qcbVar.getStickerPath();
        String W = dc7.W(qcbVar.getSticker(), null, Integer.valueOf(this.r));
        my2 my2Var = this.l;
        j(sticker, stickerPath, W, my2Var != null ? my2Var.Z0(false) : null, null, 0, qcbVar.H, qcbVar.getParentObject(), this.c0, 0);
        ly2 ly2Var = this.U;
        nm.r(ly2Var);
        nm.i3(ly2Var, 16L);
        qcbVar.setScaled(true);
        return true;
    }
}
