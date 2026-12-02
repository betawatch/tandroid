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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oy2 {
    public static TextPaint f0;
    public static volatile oy2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public p28 C;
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
    public tp8 O;
    public b31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ky2 U;
    public int V;
    public TLRPC.Document W;
    public wca X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public stb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public et6 j;
    public m8 k;
    public my2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final x25 s;
    public final im0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public gd y;
    public eu z;
    public float e = 0.0f;
    public fu5 q = fu5.e;

    public oy2() {
        x25 x25Var = new x25();
        this.s = x25Var;
        this.t = new im0(x25Var, x25Var, x25Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = ol.M(200.0f);
        this.N = new Paint(1);
        this.U = new ky2(this);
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
        bb9 bb9Var;
        String str2;
        bb9 bb9Var2;
        my2 my2Var = this.l;
        if (my2Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll d = my2Var.d();
        TLRPC.PollAnswer g = this.l.g();
        if (d == null || d.poll == null || g == null) {
            return false;
        }
        TLRPC.PollAnswerVoters E1 = t87.E1(d, g.option);
        boolean z = E1 != null && E1.voters > 0 && t87.A(d);
        boolean z2 = (t87.V4(d) || d.poll.closed || this.l.c()) ? false : true;
        boolean z3 = !z2 && t87.D(d);
        if (z) {
            bb9 bb9Var3 = new bb9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            cy5 cy5Var = new cy5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = cy5Var.G;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = xtb.E8;
            cy5Var.W(xtb.p1(0.06f, xtb.v0(i3, this.c0)));
            lm0 k = i0e.k(this.c0);
            if (view != null) {
                bb9Var = bb9Var3;
                str2 = null;
                gm0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                bb9Var = bb9Var3;
                str2 = null;
            }
            cy5Var.b(R.drawable.ic_ab_back, pf6.M0(2131753741, str2), new cy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            cy5Var.k();
            t87 x = this.l.x();
            Activity activity = this.w;
            if ((activity instanceof LaunchActivity) && x != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.N() == null || launchActivity.N().getLastFragment() == null) ? null : launchActivity.N().getLastFragment();
                if (lastFragment != null) {
                    qfc a = bb9Var.a(lastFragment, t87.B0(x.k), x.e1(), g.option, E1.voters, new ty1((Object) this, (Object) lastFragment, (byte) 11));
                    bb9Var2 = bb9Var;
                    cy5Var.q(a);
                    bb9Var2.setText(pf6.G(E1.voters, "PollVotesCount", new Object[0]));
                    bb9Var2.a.d(E1.recent_voters, false);
                    bb9Var2.setLayoutParams(tye.o(-1, 48));
                    int i4 = xtb.I5;
                    eg0 Y = xtb.Y(xtb.v0(i4, this.c0), 12, 0);
                    rub M = vub.M(i4);
                    stb stbVar = this.c0;
                    bb9Var2.setBackground(Y);
                    vub.j(bb9Var2, Y, null, M, stbVar);
                    bb9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(bb9Var2);
                    View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    vub.i(j8Var, vub.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var.setLayoutParams(tye.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                }
            }
            bb9Var2 = bb9Var;
            bb9Var2.setText(pf6.G(E1.voters, "PollVotesCount", new Object[0]));
            bb9Var2.a.d(E1.recent_voters, false);
            bb9Var2.setLayoutParams(tye.o(-1, 48));
            int i42 = xtb.I5;
            eg0 Y2 = xtb.Y(xtb.v0(i42, this.c0), 12, 0);
            rub M2 = vub.M(i42);
            stb stbVar2 = this.c0;
            bb9Var2.setBackground(Y2);
            vub.j(bb9Var2, Y2, null, M2, stbVar2);
            bb9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(bb9Var2);
            View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            j8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            vub.i(j8Var2, vub.K(0.06f, i3), this.c0);
            i = -1;
            j8Var2.setLayoutParams(tye.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, pf6.M0(2131746870, null), false, this.c0).setOnClickListener(new by2(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, pf6.M0(2131743465, str), false, this.c0).setOnClickListener(new by2(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            j8Var3.setTag(R.id.fit_width_tag, 1);
            vub.i(j8Var3, vub.K(f2, xtb.E8), this.c0);
            j8Var3.setLayoutParams(tye.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(j8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        ol.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        ol.e3(new zx2(this, (byte) 0), 200L);
        tp8 tp8Var = this.O;
        if (tp8Var != null) {
            tp8Var.animate().alpha(0.0f).translationY(ol.M(56.0f)).setDuration(150L).setInterpolator(j63.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(j63.f).start();
        }
        es7.e().k(es7.k1, 8);
    }

    public final void c() {
        d73 reactionsWindow;
        b31 b31Var = this.P;
        if (b31Var != null && (reactionsWindow = b31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            op8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(ol.M(-12.0f)), j63.h, 320L);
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
        x25 x25Var = this.s;
        x25Var.a(bitmap2);
        rl0.d(x25Var, this.y);
        this.t.d();
        this.e0 = false;
        eu euVar = this.z;
        if (euVar != null) {
            euVar.invalidate();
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
                wz9.d(new ba2(this, (byte) 11));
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
                        canvas.drawColor(xtb.p1(this.M, xtb.v0(xtb.a7, this.c0)));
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
            fu5 fu5Var = this.q;
            int i2 = fu5Var.d;
            int i3 = fu5Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - ol.M(40.0f);
            } else {
                boolean z3 = this.S;
                eu euVar = this.z;
                min = (int) (z3 ? Math.min(euVar.getWidth(), this.z.getHeight() - i4) - ol.O(40.0f) : Math.min(euVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? ol.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += ol.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, ol.M(70.0f));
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
                RectF rectF = ol.P;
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
                int M = (int) (imageReceiver.Q0.top - ol.M(((this.d / ol.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - ol.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - ol.M(30.0f));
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
                    ol.L3(this.w);
                    ol.d3(new zx2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    ol.U3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, mc9 mc9Var, my2 my2Var, stb stbVar) {
        int i;
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.i();
            this.n = this.l.n();
        }
        my2 my2Var2 = this.l;
        if ((my2Var2 == null || my2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = mc9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = mc9Var.getChildAt(i2);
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
                        boolean z = childAt instanceof r8b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((r8b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof o8b) {
                            if (((o8b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof sy2) {
                                sy2 sy2Var = (sy2) childAt;
                                if (sy2Var.a.n() != null) {
                                    byte b = sy2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && sy2Var.w) {
                                        imageReceiver.q0(ol.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof h04) {
                                imageReceiver.q0(0);
                            } else if (!(childAt instanceof a44) || ((a44) childAt).getSpan() == null) {
                                if ((childAt instanceof vkb) && (((vkb) childAt).b instanceof dm)) {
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
                            et6 et6Var = new et6((Object) this, (Object) mc9Var, i, (Object) stbVar, (byte) 18);
                            this.j = et6Var;
                            ol.e3(et6Var, 200L);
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
    public final boolean i(MotionEvent motionEvent, mc9 mc9Var, Object obj, my2 my2Var, stb stbVar) {
        int i;
        int i2;
        my2 my2Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.i();
            this.n = this.l.n();
        }
        my2 my2Var3 = this.l;
        if ((my2Var3 == null || my2Var3.h()) && (this.j != null || this.E)) {
            byte b = 1;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                ol.e3(new yw2(mc9Var, obj, b), 150L);
                et6 et6Var = this.j;
                if (et6Var != null) {
                    ol.r(et6Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof r8b) {
                            ((r8b) view3).setScaled(false);
                        } else if (view3 instanceof o8b) {
                            ((o8b) view3).setScaled(false);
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
                            int childCount = mc9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = mc9Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof r8b;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.q0(0);
                                        } else if (childAt instanceof o8b) {
                                            imageReceiver.q0(0);
                                        } else {
                                            if (childAt instanceof sy2) {
                                                sy2 sy2Var = (sy2) childAt;
                                                byte b2 = sy2Var.Q;
                                                if (b2 == 6) {
                                                    imageReceiver.q0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && sy2Var.w) {
                                                    imageReceiver.q0(ol.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof h04) {
                                                    imageReceiver.q0(0);
                                                } else if (!(childAt instanceof a44) || ((a44) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.q0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                my2Var2 = this.l;
                                                if (my2Var2 != null) {
                                                    my2Var2.q();
                                                }
                                                view = this.h;
                                                if (!(view instanceof r8b)) {
                                                    ((r8b) view).setScaled(false);
                                                } else if (view instanceof o8b) {
                                                    ((o8b) view).setScaled(false);
                                                } else if (view instanceof sy2) {
                                                    ((sy2) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                ol.S3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof r8b)) {
                                                    r8b r8bVar = (r8b) view2;
                                                    TLRPC.Document sticker = r8bVar.getSticker();
                                                    wca stickerPath = r8bVar.getStickerPath();
                                                    String V = t87.V(r8bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    my2 my2Var4 = this.l;
                                                    j(sticker, stickerPath, V, my2Var4 != null ? my2Var4.D(false) : null, null, i, r8bVar.E, r8bVar.getParentObject(), stbVar, 0);
                                                    r8bVar.setScaled(true);
                                                } else if (view2 instanceof o8b) {
                                                    o8b o8bVar = (o8b) view2;
                                                    TLRPC.Document sticker2 = o8bVar.getSticker();
                                                    String V2 = t87.V(o8bVar.getSticker(), null, Integer.valueOf(this.r));
                                                    my2 my2Var5 = this.l;
                                                    j(sticker2, null, V2, my2Var5 != null ? my2Var5.D(false) : null, null, i, false, o8bVar.getParentObject(), stbVar, 0);
                                                    o8bVar.setScaled(true);
                                                    this.i = o8bVar.h;
                                                } else if (view2 instanceof sy2) {
                                                    sy2 sy2Var2 = (sy2) view2;
                                                    TLRPC.Document document2 = sy2Var2.getDocument();
                                                    my2 my2Var6 = this.l;
                                                    j(document2, null, null, my2Var6 != null ? my2Var6.D(true) : null, sy2Var2.getBotInlineResult(), i, false, sy2Var2.getBotInlineResult() != null ? sy2Var2.getInlineBot() : sy2Var2.getParentObject(), stbVar, 0);
                                                    if (i != 1 || this.m) {
                                                        sy2Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof h04) {
                                                    TLRPC.Document document3 = ((h04) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, t87.V(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, stbVar, 0);
                                                    }
                                                } else if (view2 instanceof a44) {
                                                    om span = ((a44) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = dm.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, t87.V(document, null, Integer.valueOf(this.r)), null, null, i, false, null, stbVar, 0);
                                                    }
                                                } else if (view2 instanceof vkb) {
                                                    Drawable drawable = ((vkb) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof dm ? ((dm) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, t87.V(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, stbVar, 0);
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
                                            if (!(view instanceof r8b)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            ol.S3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof r8b)) {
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
                                } else if (f < (-ol.M(60.0f))) {
                                    this.d = -ol.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = ol.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-ol.M(55.0f))) {
                                    ky2 ky2Var = this.U;
                                    ol.r(ky2Var);
                                    ky2Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        ol.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > ol.M(10.0f)) {
                        ol.r(this.j);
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
    public final void j(TLRPC.Document document, wca wcaVar, String str, String str2, TLRPC.BotInlineResult botInlineResult, int i, boolean z, Object obj, stb stbVar, int i2) {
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
        this.c0 = stbVar;
        this.p = z;
        this.G = null;
        this.u.setColor((ol.B(xtb.v0(xtb.d6, stbVar)) > 0.721f ? 1 : (ol.B(xtb.v0(xtb.d6, stbVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.p1 = null;
        ImageReceiver imageReceiver7 = this.B;
        ky2 ky2Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && wcaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(ol.M(24.0f));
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
                    this.G = new StaticLayout(ol.H2(TextUtils.ellipsize(sx3.m(str, f0.getFontMetricsInt(), false, null, 0), f0, ol.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, ol.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (inputStickerSet != null || i == 2) {
                    ol.r(ky2Var);
                    str3 = "…";
                    ol.e3(ky2Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet n0 = hw6.d0(this.r).n0(inputStickerSet, true);
                if (n0 != null && n0.documents.isEmpty()) {
                    inputStickerSet = null;
                }
                this.a0 = inputStickerSet;
                TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
                if (t87.N4(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Z(dr5.b(document), null, dr5.c(x, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.b0(dr5.b(document), null, dr5.c(x, document), null, "webp", this.a0, 1);
                    if (t87.W3(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.b0(dr5.d(t87.F1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (t87.B4(document)) {
                            imageReceiver6.p1 = xtb.n0(stbVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i6);
                                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) && !TextUtils.isEmpty(documentAttribute2.alt)) {
                                    this.G = new StaticLayout(ol.H2(TextUtils.ellipsize(sx3.m(documentAttribute2.alt, f0.getFontMetricsInt(), false, null, 0), f0, ol.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, ol.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (t87.B4(document)) {
                }
                if (this.G == null) {
                }
            } else if (wcaVar != null) {
                imageReceiver6.e0(wcaVar.a, null, null, wcaVar.e ? "tgs" : null, 0L);
                if (wcaVar.g != null) {
                    if (this.C == null) {
                        p28 p28Var = new p28(this.z.getContext());
                        this.C = p28Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(p28Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(wcaVar.g.G, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(ol.H2(TextUtils.ellipsize(sx3.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, ol.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, ol.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                ol.r(ky2Var);
                ol.e3(ky2Var, i2 > 0 ? i2 : 1300L);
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
                this.X = wcaVar;
                this.Y = str2;
                this.Z = botInlineResult;
                this.b0 = obj;
                this.c0 = stbVar;
                this.z.invalidate();
                if (this.E) {
                    ol.e2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        ve4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    es7.e().k(es7.j1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize x2 = qe4.x(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize J0 = t87.J0(document);
                dr5 b = dr5.b(document);
                b.p = (byte) 2;
                if (J0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Y(b, null, dr5.d(J0, document), null, dr5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Z(b, null, dr5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (botInlineResult == null || botInlineResult.content == null) {
                    return;
                }
                TLRPC.WebDocument webDocument = botInlineResult.thumb;
                if ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) {
                    imageReceiver6.Y(dr5.p(b4d.c(botInlineResult.content)), null, dr5.p(b4d.c(botInlineResult.thumb)), null, dr5.p(b4d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                } else {
                    imageReceiver6.Z(dr5.p(b4d.c(botInlineResult.content)), null, dr5.p(b4d.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                }
            }
            ol.r(ky2Var);
            ol.e3(ky2Var, 2000L);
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
        this.X = wcaVar;
        this.Y = str2;
        this.Z = botInlineResult;
        this.b0 = obj;
        this.c0 = stbVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        et6 et6Var = this.j;
        if (et6Var != null) {
            ol.r(et6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof r8b) {
                ((r8b) view).setScaled(false);
            } else if (view instanceof o8b) {
                ((o8b) view).setScaled(false);
            } else if (view instanceof sy2) {
                ((sy2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(my2 my2Var) {
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = ygc.t0;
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
        this.y = new gd((byte) 16, (Context) activity, (Object) this);
        zoc zocVar = new zoc(this.y);
        gd gdVar = this.y;
        im0 im0Var = this.t;
        im0Var.h = zocVar;
        im0Var.i = gdVar;
        im0Var.g = new be9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        gd gdVar2 = this.y;
        ay2 ay2Var = new ay2(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(gdVar2, ay2Var);
        eu euVar = new eu(this, activity);
        this.z = euVar;
        euVar.setFocusable(false);
        this.y.addView(this.z, tye.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        zg7.s1(this.r);
        this.I = zg7.d1().getInt("kbd_height", ol.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        ol.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof r8b)) {
            return false;
        }
        Activity X = ol.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        r8b r8bVar = (r8b) view;
        View view2 = this.h;
        if (view2 instanceof r8b) {
            ((r8b) view2).setScaled(false);
        } else if (view2 instanceof o8b) {
            ((o8b) view2).setScaled(false);
        } else if (view2 instanceof sy2) {
            ((sy2) view2).setScaled(false);
        }
        this.h = r8bVar;
        TLRPC.Document sticker = r8bVar.getSticker();
        wca stickerPath = r8bVar.getStickerPath();
        String V = t87.V(r8bVar.getSticker(), null, Integer.valueOf(this.r));
        my2 my2Var = this.l;
        j(sticker, stickerPath, V, my2Var != null ? my2Var.D(false) : null, null, 0, r8bVar.E, r8bVar.getParentObject(), this.c0, 0);
        ky2 ky2Var = this.U;
        ol.r(ky2Var);
        ol.e3(ky2Var, 16L);
        r8bVar.setScaled(true);
        return true;
    }
}
