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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n13 {
    public static TextPaint f0;
    public static volatile n13 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public kd8 C;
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
    public q09 O;
    public c51 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final j13 U;
    public int V;
    public TLRPC.Document W;
    public xoa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public z6c c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public g27 j;
    public o8 k;
    public l13 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final eb5 s;
    public final jo0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public me y;
    public xfa z;
    public float e = 0.0f;
    public x26 q = x26.e;

    public n13() {
        eb5 eb5Var = new eb5();
        this.s = eb5Var;
        this.t = new jo0(eb5Var, eb5Var, eb5Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = cn.M(200.0f);
        this.N = new Paint(1);
        this.U = new j13(this);
    }

    public static n13 e() {
        n13 n13Var;
        n13 n13Var2 = g0;
        if (n13Var2 != null) {
            return n13Var2;
        }
        synchronized (PhotoViewer.class) {
            n13Var = g0;
            if (n13Var == null) {
                n13Var = new n13();
                g0 = n13Var;
            }
        }
        return n13Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        km9 km9Var;
        String str2;
        km9 km9Var2;
        l13 l13Var = this.l;
        if (l13Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll e = l13Var.e();
        TLRPC.PollAnswer j = this.l.j();
        if (e == null || e.poll == null || j == null) {
            return false;
        }
        TLRPC.PollAnswerVoters I1 = qh7.I1(e, j.option);
        boolean z = I1 != null && I1.voters > 0 && qh7.A(e);
        boolean z2 = (qh7.i5(e) || e.poll.closed || this.l.d()) ? false : true;
        boolean z3 = !z2 && qh7.E(e);
        if (z) {
            km9 km9Var3 = new km9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            d76 d76Var = new d76(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = d76Var.I;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = d7c.y8;
            d76Var.W(d7c.q1(0.06f, d7c.u0(i3, this.c0)));
            mo0 k = che.k(this.c0);
            if (view != null) {
                km9Var = km9Var3;
                str2 = null;
                ho0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                km9Var = km9Var3;
                str2 = null;
            }
            d76Var.b(R.drawable.ic_ab_back, uo6.M0(2131753710, str2), new b13(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            d76Var.k();
            qh7 B = this.l.B();
            Activity activity = this.w;
            if ((activity instanceof LaunchActivity) && B != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.O() == null || launchActivity.O().getLastFragment() == null) ? null : launchActivity.O().getLastFragment();
                if (lastFragment != null) {
                    ptc a = km9Var.a(lastFragment, qh7.E0(B.k), B.i1(), j.option, I1.voters, new uw1(this, lastFragment, (byte) 13));
                    km9Var2 = km9Var;
                    d76Var.q(a);
                    km9Var2.setText(uo6.G(I1.voters, "PollVotesCount", new Object[0]));
                    km9Var2.a.d(I1.recent_voters, false);
                    km9Var2.setLayoutParams(eff.o(-1, 48));
                    int i4 = d7c.C5;
                    k3a W = d7c.W(d7c.u0(i4, this.c0), 12, 0);
                    b8c M = f8c.M(i4);
                    z6c z6cVar = this.c0;
                    km9Var2.setBackground(W);
                    f8c.j(km9Var2, W, null, M, z6cVar);
                    km9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(km9Var2);
                    View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    f8c.i(l8Var, f8c.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var.setLayoutParams(eff.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                }
            }
            km9Var2 = km9Var;
            km9Var2.setText(uo6.G(I1.voters, "PollVotesCount", new Object[0]));
            km9Var2.a.d(I1.recent_voters, false);
            km9Var2.setLayoutParams(eff.o(-1, 48));
            int i42 = d7c.C5;
            k3a W2 = d7c.W(d7c.u0(i42, this.c0), 12, 0);
            b8c M2 = f8c.M(i42);
            z6c z6cVar2 = this.c0;
            km9Var2.setBackground(W2);
            f8c.j(km9Var2, W2, null, M2, z6cVar2);
            km9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(km9Var2);
            View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            l8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            f8c.i(l8Var2, f8c.K(0.06f, i3), this.c0);
            i = -1;
            l8Var2.setLayoutParams(eff.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, uo6.M0(2131746720, null), false, this.c0).setOnClickListener(new a13(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, uo6.M0(2131743273, str), false, this.c0).setOnClickListener(new a13(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            l8Var3.setTag(R.id.fit_width_tag, 1);
            f8c.i(l8Var3, f8c.K(f2, d7c.y8), this.c0);
            l8Var3.setLayoutParams(eff.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        cn.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        cn.h3(new y03(this, (byte) 0), 200L);
        q09 q09Var = this.O;
        if (q09Var != null) {
            q09Var.animate().alpha(0.0f).translationY(cn.M(56.0f)).setDuration(150L).setInterpolator(k93.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(k93.f).start();
        }
        v28.e().k(v28.m1, 8);
    }

    public final void c() {
        ea3 reactionsWindow;
        c51 c51Var = this.P;
        if (c51Var != null && (reactionsWindow = c51Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            k09.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(cn.M(-12.0f)), k93.h, 320L);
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
        eb5 eb5Var = this.s;
        eb5Var.b(bitmap2);
        un0.d(eb5Var, this.y);
        this.t.d();
        this.e0 = false;
        xfa xfaVar = this.z;
        if (xfaVar != null) {
            xfaVar.invalidate();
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
                qba.d(new nc2(this, (byte) 11));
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
                        canvas.drawColor(d7c.q1(this.M, d7c.u0(d7c.U6, this.c0)));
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
            x26 x26Var = this.q;
            int i2 = x26Var.d;
            int i3 = x26Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - cn.M(40.0f);
            } else {
                boolean z3 = this.S;
                xfa xfaVar = this.z;
                min = (int) (z3 ? Math.min(xfaVar.getWidth(), this.z.getHeight() - i4) - cn.O(40.0f) : Math.min(xfaVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? cn.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += cn.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, cn.M(70.0f));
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
                RectF rectF = cn.P;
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
                int M = (int) (imageReceiver.T0.top - cn.M(((this.d / cn.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - cn.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - cn.M(30.0f));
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
                    cn.O3(this.w);
                    cn.g3(new y03(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    cn.X3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, un9 un9Var, l13 l13Var, z6c z6cVar) {
        int i;
        this.l = l13Var;
        if (l13Var != null) {
            this.m = l13Var.n();
            this.n = this.l.s();
        }
        l13 l13Var2 = this.l;
        if ((l13Var2 == null || l13Var2.l()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = un9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = un9Var.getChildAt(i2);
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
                        boolean z = childAt instanceof nlb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((nlb) childAt).a.D()) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof klb) {
                            if (((klb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof r13) {
                                r13 r13Var = (r13) childAt;
                                if (r13Var.a.m() != null) {
                                    byte b = r13Var.T;
                                    if (b == 6) {
                                        imageReceiver.p0(0);
                                        i = 0;
                                    } else if (b == 2 && r13Var.w) {
                                        imageReceiver.p0(cn.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof f54) {
                                imageReceiver.p0(0);
                            } else if (!(childAt instanceof w84) || ((w84) childAt).getSpan() == null) {
                                if ((childAt instanceof byb) && (((byb) childAt).b instanceof rn)) {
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
                            g27 g27Var = new g27((Object) this, (Object) un9Var, i, (Object) z6cVar, (byte) 18);
                            this.j = g27Var;
                            cn.h3(g27Var, 200L);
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
    public final boolean i(MotionEvent motionEvent, un9 un9Var, Object obj, l13 l13Var, z6c z6cVar) {
        int i;
        int i2;
        l13 l13Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = l13Var;
        if (l13Var != null) {
            this.m = l13Var.n();
            this.n = this.l.s();
        }
        l13 l13Var3 = this.l;
        if ((l13Var3 == null || l13Var3.l()) && (this.j != null || this.E)) {
            byte b = 2;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                cn.h3(new yz2(un9Var, obj, b), 150L);
                g27 g27Var = this.j;
                if (g27Var != null) {
                    cn.r(g27Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof nlb) {
                            ((nlb) view3).setScaled(false);
                        } else if (view3 instanceof klb) {
                            ((klb) view3).setScaled(false);
                        } else if (view3 instanceof r13) {
                            ((r13) view3).setScaled(false);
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
                            int childCount = un9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = un9Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof nlb;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.p0(0);
                                        } else if (childAt instanceof klb) {
                                            imageReceiver.p0(0);
                                        } else {
                                            if (childAt instanceof r13) {
                                                r13 r13Var = (r13) childAt;
                                                byte b2 = r13Var.T;
                                                if (b2 == 6) {
                                                    imageReceiver.p0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && r13Var.w) {
                                                    imageReceiver.p0(cn.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof f54) {
                                                    imageReceiver.p0(0);
                                                } else if (!(childAt instanceof w84) || ((w84) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.p0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                l13Var2 = this.l;
                                                if (l13Var2 != null) {
                                                    l13Var2.v();
                                                }
                                                view = this.h;
                                                if (!(view instanceof nlb)) {
                                                    ((nlb) view).setScaled(false);
                                                } else if (view instanceof klb) {
                                                    ((klb) view).setScaled(false);
                                                } else if (view instanceof r13) {
                                                    ((r13) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                cn.V3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof nlb)) {
                                                    nlb nlbVar = (nlb) view2;
                                                    TLRPC.Document sticker = nlbVar.getSticker();
                                                    xoa stickerPath = nlbVar.getStickerPath();
                                                    String W = qh7.W(nlbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    l13 l13Var4 = this.l;
                                                    j(sticker, stickerPath, W, l13Var4 != null ? l13Var4.I(false) : null, null, i, nlbVar.H, nlbVar.getParentObject(), z6cVar, 0);
                                                    nlbVar.setScaled(true);
                                                } else if (view2 instanceof klb) {
                                                    klb klbVar = (klb) view2;
                                                    TLRPC.Document sticker2 = klbVar.getSticker();
                                                    String W2 = qh7.W(klbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    l13 l13Var5 = this.l;
                                                    j(sticker2, null, W2, l13Var5 != null ? l13Var5.I(false) : null, null, i, false, klbVar.getParentObject(), z6cVar, 0);
                                                    klbVar.setScaled(true);
                                                    this.i = klbVar.h;
                                                } else if (view2 instanceof r13) {
                                                    r13 r13Var2 = (r13) view2;
                                                    TLRPC.Document document2 = r13Var2.getDocument();
                                                    l13 l13Var6 = this.l;
                                                    j(document2, null, null, l13Var6 != null ? l13Var6.I(true) : null, r13Var2.getBotInlineResult(), i, false, r13Var2.getBotInlineResult() != null ? r13Var2.getInlineBot() : r13Var2.getParentObject(), z6cVar, 0);
                                                    if (i != 1 || this.m) {
                                                        r13Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof f54) {
                                                    TLRPC.Document document3 = ((f54) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, qh7.W(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, z6cVar, 0);
                                                    }
                                                } else if (view2 instanceof w84) {
                                                    co span = ((w84) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = rn.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, qh7.W(document, null, Integer.valueOf(this.r)), null, null, i, false, null, z6cVar, 0);
                                                    }
                                                } else if (view2 instanceof byb) {
                                                    Drawable drawable = ((byb) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof rn ? ((rn) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, qh7.W(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, z6cVar, 0);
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
                                            l13Var2 = this.l;
                                            if (l13Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof nlb)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            cn.V3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof nlb)) {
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
                                } else if (f < (-cn.M(60.0f))) {
                                    this.d = -cn.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = cn.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-cn.M(55.0f))) {
                                    j13 j13Var = this.U;
                                    cn.r(j13Var);
                                    j13Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        cn.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > cn.M(10.0f)) {
                        cn.r(this.j);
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
    public final void j(TLRPC.Document document, xoa xoaVar, String str, String str2, TLRPC.BotInlineResult botInlineResult, int i, boolean z, Object obj, z6c z6cVar, int i2) {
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
        this.c0 = z6cVar;
        this.p = z;
        this.G = null;
        this.u.setColor((cn.B(d7c.u0(d7c.X5, z6cVar)) > 0.721f ? 1 : (cn.B(d7c.u0(d7c.X5, z6cVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.r1 = null;
        ImageReceiver imageReceiver7 = this.B;
        j13 j13Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && xoaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(cn.M(24.0f));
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
                    this.G = new StaticLayout(cn.K2(TextUtils.ellipsize(s24.m(str, f0.getFontMetricsInt(), false, null, 0), f0, cn.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, cn.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (inputStickerSet != null || i == 2) {
                    cn.r(j13Var);
                    str3 = "…";
                    cn.h3(j13Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet o0 = i57.e0(this.r).o0(inputStickerSet, true);
                if (o0 != null && o0.documents.isEmpty()) {
                    inputStickerSet = null;
                }
                this.a0 = inputStickerSet;
                TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
                if (qh7.a5(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Y(tz5.b(document), null, tz5.c(y, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.a0(tz5.b(document), null, tz5.c(y, document), null, "webp", this.a0, 1);
                    if (qh7.i4(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.a0(tz5.d(qh7.J1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (qh7.N4(document)) {
                            imageReceiver6.r1 = d7c.m0(z6cVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i6);
                                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) && !TextUtils.isEmpty(documentAttribute2.alt)) {
                                    this.G = new StaticLayout(cn.K2(TextUtils.ellipsize(s24.m(documentAttribute2.alt, f0.getFontMetricsInt(), false, null, 0), f0, cn.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, cn.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (qh7.N4(document)) {
                }
                if (this.G == null) {
                }
            } else if (xoaVar != null) {
                imageReceiver6.d0(xoaVar.a, null, null, xoaVar.e ? "tgs" : null, 0L);
                if (xoaVar.g != null) {
                    if (this.C == null) {
                        kd8 kd8Var = new kd8(this.z.getContext());
                        this.C = kd8Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(kd8Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(xoaVar.g.H, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(cn.K2(TextUtils.ellipsize(s24.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, cn.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, cn.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                cn.r(j13Var);
                cn.h3(j13Var, i2 > 0 ? i2 : 1300L);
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
                this.X = xoaVar;
                this.Y = str2;
                this.Z = botInlineResult;
                this.b0 = obj;
                this.c0 = z6cVar;
                this.z.invalidate();
                if (this.E) {
                    cn.h2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        rk4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    v28.e().k(v28.l1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize y2 = mk4.y(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize N0 = qh7.N0(document);
                tz5 b = tz5.b(document);
                b.p = (byte) 2;
                if (N0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.X(b, null, tz5.d(N0, document), null, tz5.c(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Y(b, null, tz5.c(y2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (botInlineResult == null || botInlineResult.content == null) {
                    return;
                }
                TLRPC.WebDocument webDocument = botInlineResult.thumb;
                if ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) {
                    imageReceiver6.X(tz5.p(bkd.c(botInlineResult.content)), null, tz5.p(bkd.c(botInlineResult.thumb)), null, tz5.p(bkd.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                } else {
                    imageReceiver6.Y(tz5.p(bkd.c(botInlineResult.content)), null, tz5.p(bkd.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                }
            }
            cn.r(j13Var);
            cn.h3(j13Var, 2000L);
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
        this.X = xoaVar;
        this.Y = str2;
        this.Z = botInlineResult;
        this.b0 = obj;
        this.c0 = z6cVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        g27 g27Var = this.j;
        if (g27Var != null) {
            cn.r(g27Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof nlb) {
                ((nlb) view).setScaled(false);
            } else if (view instanceof klb) {
                ((klb) view).setScaled(false);
            } else if (view instanceof r13) {
                ((r13) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(l13 l13Var) {
        this.l = l13Var;
        if (l13Var != null) {
            this.m = l13Var.n();
            this.n = this.l.s();
        }
    }

    public final void m(Activity activity) {
        int i = yuc.w0;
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
        r4d r4dVar = new r4d(this.y);
        me meVar = this.y;
        jo0 jo0Var = this.t;
        jo0Var.h = r4dVar;
        jo0Var.i = meVar;
        jo0Var.g = new hp9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        me meVar2 = this.y;
        z03 z03Var = new z03(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(meVar2, z03Var);
        xfa xfaVar = new xfa(this, activity);
        this.z = xfaVar;
        xfaVar.setFocusable(false);
        this.y.addView(this.z, eff.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        cq7.w1(this.r);
        this.I = cq7.f1().getInt("kbd_height", cn.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        cn.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.o0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof nlb)) {
            return false;
        }
        Activity X = cn.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        nlb nlbVar = (nlb) view;
        View view2 = this.h;
        if (view2 instanceof nlb) {
            ((nlb) view2).setScaled(false);
        } else if (view2 instanceof klb) {
            ((klb) view2).setScaled(false);
        } else if (view2 instanceof r13) {
            ((r13) view2).setScaled(false);
        }
        this.h = nlbVar;
        TLRPC.Document sticker = nlbVar.getSticker();
        xoa stickerPath = nlbVar.getStickerPath();
        String W = qh7.W(nlbVar.getSticker(), null, Integer.valueOf(this.r));
        l13 l13Var = this.l;
        j(sticker, stickerPath, W, l13Var != null ? l13Var.I(false) : null, null, 0, nlbVar.H, nlbVar.getParentObject(), this.c0, 0);
        j13 j13Var = this.U;
        cn.r(j13Var);
        cn.h3(j13Var, 16L);
        nlbVar.setScaled(true);
        return true;
    }
}
