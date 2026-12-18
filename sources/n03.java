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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n03 {
    public static TextPaint f0;
    public static volatile n03 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public vc8 C;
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
    public c09 O;
    public e41 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final j03 U;
    public int V;
    public TLRPC.Document W;
    public goa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public f6c c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public i17 j;
    public o8 k;
    public l03 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final x95 s;
    public final jn0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ld y;
    public gfa z;
    public float e = 0.0f;
    public u16 q = u16.e;

    public n03() {
        x95 x95Var = new x95();
        this.s = x95Var;
        this.t = new jn0(x95Var, x95Var, x95Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = cm.M(200.0f);
        this.N = new Paint(1);
        this.U = new j03(this);
    }

    public static n03 e() {
        n03 n03Var;
        n03 n03Var2 = g0;
        if (n03Var2 != null) {
            return n03Var2;
        }
        synchronized (PhotoViewer.class) {
            n03Var = g0;
            if (n03Var == null) {
                n03Var = new n03();
                g0 = n03Var;
            }
        }
        return n03Var;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        ql9 ql9Var;
        String str2;
        ql9 ql9Var2;
        l03 l03Var = this.l;
        if (l03Var == null) {
            return false;
        }
        TLRPC.TL_messageMediaPoll e = l03Var.e();
        TLRPC.PollAnswer j = this.l.j();
        if (e == null || e.poll == null || j == null) {
            return false;
        }
        TLRPC.PollAnswerVoters F1 = ug7.F1(e, j.option);
        boolean z = F1 != null && F1.voters > 0 && ug7.A(e);
        boolean z2 = (ug7.b5(e) || e.poll.closed || this.l.d()) ? false : true;
        boolean z3 = !z2 && ug7.D(e);
        if (z) {
            ql9 ql9Var3 = new ql9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
            y56 y56Var = new y56(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
            View view = y56Var.I;
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
            int i3 = j6c.y8;
            y56Var.W(j6c.p1(0.06f, j6c.u0(i3, this.c0)));
            nn0 k = pfe.k(this.c0);
            if (view != null) {
                ql9Var = ql9Var3;
                str2 = null;
                hn0 c = this.t.c(view, null, true);
                c.q(k);
                view.setBackground(c);
            } else {
                ql9Var = ql9Var3;
                str2 = null;
            }
            y56Var.b(R.drawable.ic_ab_back, on6.M0(2131753742, str2), new b03(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
            y56Var.k();
            ug7 B = this.l.B();
            Activity activity = this.w;
            byte b2 = 12;
            if ((activity instanceof LaunchActivity) && B != null) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                e lastFragment = (launchActivity.N() == null || launchActivity.N().getLastFragment() == null) ? null : launchActivity.N().getLastFragment();
                if (lastFragment != null) {
                    qsc a = ql9Var.a(lastFragment, ug7.B0(B.k), B.f1(), j.option, F1.voters, new py1(this, lastFragment, b2));
                    ql9Var2 = ql9Var;
                    y56Var.q(a);
                    ql9Var2.setText(on6.G(F1.voters, "PollVotesCount", new Object[0]));
                    ql9Var2.a.d(F1.recent_voters, false);
                    ql9Var2.setLayoutParams(zdf.o(-1, 48));
                    int i4 = j6c.C5;
                    w2a V = j6c.V(j6c.u0(i4, this.c0), 12, 0);
                    i7c M = m7c.M(i4);
                    f6c f6cVar = this.c0;
                    ql9Var2.setBackground(V);
                    m7c.j(ql9Var2, V, null, M, f6cVar);
                    ql9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ql9Var2);
                    View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    f = 0.06f;
                    m7c.i(l8Var, m7c.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var.setLayoutParams(zdf.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                }
            }
            ql9Var2 = ql9Var;
            ql9Var2.setText(on6.G(F1.voters, "PollVotesCount", new Object[0]));
            ql9Var2.a.d(F1.recent_voters, false);
            ql9Var2.setLayoutParams(zdf.o(-1, 48));
            int i42 = j6c.C5;
            w2a V2 = j6c.V(j6c.u0(i42, this.c0), 12, 0);
            i7c M2 = m7c.M(i42);
            f6c f6cVar2 = this.c0;
            ql9Var2.setBackground(V2);
            m7c.j(ql9Var2, V2, null, M2, f6cVar2);
            ql9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ql9Var2);
            View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
            l8Var2.setTag(R.id.fit_width_tag, 1);
            f = 0.06f;
            m7c.i(l8Var2, m7c.K(0.06f, i3), this.c0);
            i = -1;
            l8Var2.setLayoutParams(zdf.o(-1, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
        } else {
            f = 0.06f;
            i = -1;
        }
        if (z2) {
            i2 = i;
            str = null;
            f2 = f;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, on6.M0(2131746762, null), false, this.c0).setOnClickListener(new a03(this, (byte) 2));
        } else {
            f2 = f;
            i2 = i;
            str = null;
        }
        if (z3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_unvote, on6.M0(2131743346, str), false, this.c0).setOnClickListener(new a03(this, (byte) 3));
        } else {
            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        }
        if (!z && (z2 || z3)) {
            View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
            l8Var3.setTag(R.id.fit_width_tag, 1);
            m7c.i(l8Var3, m7c.K(f2, j6c.y8), this.c0);
            l8Var3.setLayoutParams(zdf.o(i2, 8));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
        }
        return z || z2 || z3;
    }

    public final void b() {
        if (this.w == null || this.K) {
            return;
        }
        cm.r(this.U);
        this.F = 1.0f;
        this.H = System.currentTimeMillis();
        this.z.invalidate();
        this.W = null;
        this.a0 = null;
        this.Y = null;
        this.l = null;
        this.E = false;
        cm.g3(new yz2(this, (byte) 0), 200L);
        c09 c09Var = this.O;
        if (c09Var != null) {
            c09Var.animate().alpha(0.0f).translationY(cm.M(56.0f)).setDuration(150L).setInterpolator(i83.f).start();
        }
        FrameLayout frameLayout = this.Q;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(i83.f).start();
        }
        v18.e().k(v18.m1, 8);
    }

    public final void c() {
        c93 reactionsWindow;
        e41 e41Var = this.P;
        if (e41Var != null && (reactionsWindow = e41Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            wz8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(cm.M(-12.0f)), i83.h, 320L);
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
        x95 x95Var = this.s;
        x95Var.c(bitmap2);
        um0.d(x95Var, this.y);
        this.t.d();
        this.e0 = false;
        gfa gfaVar = this.z;
        if (gfaVar != null) {
            gfaVar.invalidate();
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
                cba.d(new ob2(this, (byte) 11));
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
                        canvas.drawColor(j6c.p1(this.M, j6c.u0(j6c.U6, this.c0)));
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
            u16 u16Var = this.q;
            int i2 = u16Var.d;
            int i3 = u16Var.b;
            int i4 = i2 + i3;
            if (this.V == 1) {
                min = Math.min(this.z.getWidth(), this.z.getHeight() - i4) - cm.M(40.0f);
            } else {
                boolean z3 = this.S;
                gfa gfaVar = this.z;
                min = (int) (z3 ? Math.min(gfaVar.getWidth(), this.z.getHeight() - i4) - cm.O(40.0f) : Math.min(gfaVar.getWidth(), this.z.getHeight() - i4) / 1.8f);
            }
            float max = Math.max((min / 2) + i3 + (this.G != null ? cm.M(40.0f) : 0), ((this.z.getHeight() - i4) - this.I) / 2);
            if (this.S) {
                max += cm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i5 = (int) (min * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, cm.M(70.0f));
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
                RectF rectF = cm.P;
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
                int M = (int) (imageReceiver.T0.top - cm.M(((this.d / cm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - cm.M(30.0f));
                } else {
                    canvas.translate((-r2.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - cm.M(30.0f));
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
                    cm.N3(this.w);
                    cm.f3(new yz2(this, b));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    cm.W3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, bn9 bn9Var, l03 l03Var, f6c f6cVar) {
        int i;
        this.l = l03Var;
        if (l03Var != null) {
            this.m = l03Var.n();
            this.n = this.l.s();
        }
        l03 l03Var2 = this.l;
        if ((l03Var2 == null || l03Var2.l()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = bn9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = bn9Var.getChildAt(i2);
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
                        boolean z = childAt instanceof pkb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((pkb) childAt).a.D()) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof mkb) {
                            if (((mkb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof r03) {
                                r03 r03Var = (r03) childAt;
                                if (r03Var.a.m() != null) {
                                    byte b = r03Var.T;
                                    if (b == 6) {
                                        imageReceiver.p0(0);
                                        i = 0;
                                    } else if (b == 2 && r03Var.w) {
                                        imageReceiver.p0(cm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof a44) {
                                imageReceiver.p0(0);
                            } else if (!(childAt instanceof r74) || ((r74) childAt).getSpan() == null) {
                                if ((childAt instanceof fxb) && (((fxb) childAt).b instanceof rm)) {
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
                            i17 i17Var = new i17((Object) this, (Object) bn9Var, i, (Object) f6cVar, (byte) 18);
                            this.j = i17Var;
                            cm.g3(i17Var, 200L);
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
    public final boolean i(MotionEvent motionEvent, bn9 bn9Var, Object obj, l03 l03Var, f6c f6cVar) {
        int i;
        int i2;
        l03 l03Var2;
        View view;
        View view2;
        TLRPC.Document document;
        this.l = l03Var;
        if (l03Var != null) {
            this.m = l03Var.n();
            this.n = this.l.s();
        }
        l03 l03Var3 = this.l;
        if ((l03Var3 == null || l03Var3.l()) && (this.j != null || this.E)) {
            byte b = 1;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 6) {
                cm.g3(new xy2(bn9Var, obj, b), 150L);
                i17 i17Var = this.j;
                if (i17Var != null) {
                    cm.r(i17Var);
                    this.j = null;
                    return false;
                }
                if (this.E) {
                    b();
                    View view3 = this.h;
                    if (view3 != null) {
                        if (view3 instanceof pkb) {
                            ((pkb) view3).setScaled(false);
                        } else if (view3 instanceof mkb) {
                            ((mkb) view3).setScaled(false);
                        } else if (view3 instanceof r03) {
                            ((r03) view3).setScaled(false);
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
                            int childCount = bn9Var.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount) {
                                    View childAt = bn9Var.getChildAt(i3);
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
                                        boolean z = childAt instanceof pkb;
                                        ImageReceiver imageReceiver = this.A;
                                        if (z) {
                                            imageReceiver.p0(0);
                                        } else if (childAt instanceof mkb) {
                                            imageReceiver.p0(0);
                                        } else {
                                            if (childAt instanceof r03) {
                                                r03 r03Var = (r03) childAt;
                                                byte b2 = r03Var.T;
                                                if (b2 == 6) {
                                                    imageReceiver.p0(0);
                                                    i2 = 0;
                                                } else if (b2 == 2 && r03Var.w) {
                                                    imageReceiver.p0(cm.M(6.0f));
                                                    i2 = 1;
                                                } else {
                                                    i2 = -1;
                                                }
                                                i = i2;
                                            } else {
                                                if (childAt instanceof a44) {
                                                    imageReceiver.p0(0);
                                                } else if (!(childAt instanceof r74) || ((r74) childAt).getSpan() == null) {
                                                    i = -1;
                                                } else {
                                                    imageReceiver.p0(0);
                                                }
                                                i = 2;
                                            }
                                            if (i != -1 && childAt != this.h) {
                                                l03Var2 = this.l;
                                                if (l03Var2 != null) {
                                                    l03Var2.v();
                                                }
                                                view = this.h;
                                                if (!(view instanceof pkb)) {
                                                    ((pkb) view).setScaled(false);
                                                } else if (view instanceof mkb) {
                                                    ((mkb) view).setScaled(false);
                                                } else if (view instanceof r03) {
                                                    ((r03) view).setScaled(false);
                                                }
                                                this.h = childAt;
                                                this.i = false;
                                                this.K = false;
                                                this.R = false;
                                                d();
                                                cm.U3(this.O, false);
                                                view2 = this.h;
                                                if (!(view2 instanceof pkb)) {
                                                    pkb pkbVar = (pkb) view2;
                                                    TLRPC.Document sticker = pkbVar.getSticker();
                                                    goa stickerPath = pkbVar.getStickerPath();
                                                    String V = ug7.V(pkbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    l03 l03Var4 = this.l;
                                                    j(sticker, stickerPath, V, l03Var4 != null ? l03Var4.I(false) : null, null, i, pkbVar.H, pkbVar.getParentObject(), f6cVar, 0);
                                                    pkbVar.setScaled(true);
                                                } else if (view2 instanceof mkb) {
                                                    mkb mkbVar = (mkb) view2;
                                                    TLRPC.Document sticker2 = mkbVar.getSticker();
                                                    String V2 = ug7.V(mkbVar.getSticker(), null, Integer.valueOf(this.r));
                                                    l03 l03Var5 = this.l;
                                                    j(sticker2, null, V2, l03Var5 != null ? l03Var5.I(false) : null, null, i, false, mkbVar.getParentObject(), f6cVar, 0);
                                                    mkbVar.setScaled(true);
                                                    this.i = mkbVar.h;
                                                } else if (view2 instanceof r03) {
                                                    r03 r03Var2 = (r03) view2;
                                                    TLRPC.Document document2 = r03Var2.getDocument();
                                                    l03 l03Var6 = this.l;
                                                    j(document2, null, null, l03Var6 != null ? l03Var6.I(true) : null, r03Var2.getBotInlineResult(), i, false, r03Var2.getBotInlineResult() != null ? r03Var2.getInlineBot() : r03Var2.getParentObject(), f6cVar, 0);
                                                    if (i != 1 || this.m) {
                                                        r03Var2.setScaled(true);
                                                    }
                                                } else if (view2 instanceof a44) {
                                                    TLRPC.Document document3 = ((a44) view2).getDocument();
                                                    if (document3 != null) {
                                                        j(document3, null, ug7.V(document3, null, Integer.valueOf(this.r)), null, null, i, false, null, f6cVar, 0);
                                                    }
                                                } else if (view2 instanceof r74) {
                                                    cn span = ((r74) view2).getSpan();
                                                    if (span != null) {
                                                        TLRPC.Document document4 = span.document;
                                                        if (document4 == null) {
                                                            document4 = rm.e(this.r, span.getDocumentId());
                                                        }
                                                        document = document4;
                                                    } else {
                                                        document = null;
                                                    }
                                                    if (document != null) {
                                                        j(document, null, ug7.V(document, null, Integer.valueOf(this.r)), null, null, i, false, null, f6cVar, 0);
                                                    }
                                                } else if (view2 instanceof fxb) {
                                                    Drawable drawable = ((fxb) view2).b;
                                                    TLRPC.Document document5 = drawable instanceof rm ? ((rm) drawable).e : null;
                                                    if (document5 != null) {
                                                        j(document5, null, ug7.V(document5, null, Integer.valueOf(this.r)), null, null, i, false, null, f6cVar, 0);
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
                                            l03Var2 = this.l;
                                            if (l03Var2 != null) {
                                            }
                                            view = this.h;
                                            if (!(view instanceof pkb)) {
                                            }
                                            this.h = childAt;
                                            this.i = false;
                                            this.K = false;
                                            this.R = false;
                                            d();
                                            cm.U3(this.O, false);
                                            view2 = this.h;
                                            if (!(view2 instanceof pkb)) {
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
                                } else if (f < (-cm.M(60.0f))) {
                                    this.d = -cm.M(60.0f);
                                }
                                float f2 = this.d;
                                float M = cm.M(200.0f);
                                this.e = (-((1.0f - (1.0f / (((Math.abs(f2) * 0.55f) / M) + 1.0f))) * M)) * (f2 >= 0.0f ? -1.0f : 1.0f);
                                this.z.invalidate();
                                if (this.d <= (-cm.M(55.0f))) {
                                    j03 j03Var = this.U;
                                    cm.r(j03Var);
                                    j03Var.run();
                                    return true;
                                }
                            }
                        }
                    }
                    return true;
                }
                if (this.j != null) {
                    if (motionEvent.getAction() != 2) {
                        cm.r(this.j);
                        this.j = null;
                        return false;
                    }
                    if (Math.hypot(this.a - motionEvent.getX(), this.b - motionEvent.getY()) > cm.M(10.0f)) {
                        cm.r(this.j);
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
    public final void j(TLRPC.Document document, goa goaVar, String str, String str2, TLRPC.BotInlineResult botInlineResult, int i, boolean z, Object obj, f6c f6cVar, int i2) {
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
        this.c0 = f6cVar;
        this.p = z;
        this.G = null;
        this.u.setColor((cm.B(j6c.u0(j6c.X5, f6cVar)) > 0.721f ? 1 : (cm.B(j6c.u0(j6c.X5, f6cVar)) == 0.721f ? 0 : -1)) < 0 ? 1895825408 : 1692853990);
        this.S = false;
        ImageReceiver imageReceiver6 = this.A;
        imageReceiver6.r1 = null;
        ImageReceiver imageReceiver7 = this.B;
        j03 j03Var = this.U;
        if (i == 0 || i == 2 || i == 3) {
            imageReceiver = imageReceiver7;
            if (document == null && goaVar == null) {
                return;
            }
            if (f0 == null) {
                TextPaint textPaint = new TextPaint(1);
                f0 = textPaint;
                textPaint.setTextSize(cm.M(24.0f));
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
                    this.G = new StaticLayout(cm.J2(TextUtils.ellipsize(m14.m(str, f0.getFontMetricsInt(), false, null, 0), f0, cm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, cm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                } else {
                    imageReceiver4 = imageReceiver;
                    imageReceiver5 = imageReceiver6;
                }
                if (inputStickerSet != null || i == 2) {
                    cm.r(j03Var);
                    str3 = "…";
                    cm.g3(j03Var, i2 > 0 ? i2 : 1300L);
                } else {
                    str3 = "…";
                }
                TLRPC.TL_messages_stickerSet n0 = l47.d0(this.r).n0(inputStickerSet, true);
                if (n0 != null && n0.documents.isEmpty()) {
                    inputStickerSet = null;
                }
                this.a0 = inputStickerSet;
                TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
                if (ug7.T4(document)) {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.Y(qy5.b(document), null, qy5.c(x, document), null, null, 0L, "webp", this.a0, 1);
                } else {
                    imageReceiver6 = imageReceiver5;
                    imageReceiver6.a0(qy5.b(document), null, qy5.c(x, document), null, "webp", this.a0, 1);
                    if (ug7.b4(document)) {
                        this.S = true;
                        ImageReceiver imageReceiver8 = imageReceiver4;
                        imageReceiver8.a0(qy5.d(ug7.G1(document), document), null, null, null, "tgs", this.a0, 1);
                        imageReceiver = imageReceiver8;
                        if (ug7.G4(document)) {
                            imageReceiver6.r1 = j6c.l0(f6cVar);
                        }
                        if (this.G == null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= document.attributes.size()) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i6);
                                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) && !TextUtils.isEmpty(documentAttribute2.alt)) {
                                    this.G = new StaticLayout(cm.J2(TextUtils.ellipsize(m14.m(documentAttribute2.alt, f0.getFontMetricsInt(), false, null, 0), f0, cm.M(200.0f), TextUtils.TruncateAt.END), "", str3), f0, cm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                imageReceiver = imageReceiver4;
                if (ug7.G4(document)) {
                }
                if (this.G == null) {
                }
            } else if (goaVar != null) {
                imageReceiver6.d0(goaVar.a, null, null, goaVar.e ? "tgs" : null, 0L);
                if (goaVar.g != null) {
                    if (this.C == null) {
                        vc8 vc8Var = new vc8(this.z.getContext());
                        this.C = vc8Var;
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                        this.z.addView(vc8Var, new FrameLayout.LayoutParams(512, 512));
                    } else {
                        imageReceiver2 = imageReceiver;
                        imageReceiver3 = imageReceiver6;
                    }
                    r14 = 0;
                    this.C.b(goaVar.g.H, true, true, false);
                } else {
                    imageReceiver2 = imageReceiver;
                    imageReceiver3 = imageReceiver6;
                    r14 = 0;
                }
                if (str != null) {
                    this.G = new StaticLayout(cm.J2(TextUtils.ellipsize(m14.m(str, f0.getFontMetricsInt(), r14, null, r14), f0, cm.M(200.0f), TextUtils.TruncateAt.END), "", "…"), f0, cm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                }
                this.l.getClass();
                cm.r(j03Var);
                cm.g3(j03Var, i2 > 0 ? i2 : 1300L);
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
                this.X = goaVar;
                this.Y = str2;
                this.Z = botInlineResult;
                this.b0 = obj;
                this.c0 = f6cVar;
                this.z.invalidate();
                if (this.E) {
                    cm.g2(this.w);
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                        z2 = true;
                    } catch (Exception e) {
                        z2 = true;
                        pj4.g(e, true);
                    }
                    ((WindowManager) this.w.getSystemService("window")).addView(this.y, this.x);
                    this.E = z2;
                    this.F = 0.0f;
                    this.c = -10000.0f;
                    this.g = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.H = System.currentTimeMillis();
                    v18.e().k(v18.l1, 8);
                    return;
                }
                return;
            }
        } else {
            if (document != null) {
                TLRPC.PhotoSize x2 = kj4.x(document.thumbs, 90, false, null, false);
                TLRPC.VideoSize K0 = ug7.K0(document);
                qy5 b = qy5.b(document);
                b.p = (byte) 2;
                if (K0 != null) {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.X(b, null, qy5.d(K0, document), null, qy5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                } else {
                    imageReceiver = imageReceiver7;
                    imageReceiver6.Y(b, null, qy5.c(x2, document), "90_90_b", null, document.size, null, "gif" + document, 0);
                }
            } else {
                imageReceiver = imageReceiver7;
                if (botInlineResult == null || botInlineResult.content == null) {
                    return;
                }
                TLRPC.WebDocument webDocument = botInlineResult.thumb;
                if ((webDocument instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument.mime_type)) {
                    imageReceiver6.X(qy5.p(vid.c(botInlineResult.content)), null, qy5.p(vid.c(botInlineResult.thumb)), null, qy5.p(vid.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                } else {
                    imageReceiver6.Y(qy5.p(vid.c(botInlineResult.content)), null, qy5.p(vid.c(botInlineResult.thumb)), "90_90_b", null, botInlineResult.content.size, null, "gif" + botInlineResult, 1);
                }
            }
            cm.r(j03Var);
            cm.g3(j03Var, 2000L);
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
        this.X = goaVar;
        this.Y = str2;
        this.Z = botInlineResult;
        this.b0 = obj;
        this.c0 = f6cVar;
        this.z.invalidate();
        if (this.E) {
        }
    }

    public final void k() {
        i17 i17Var = this.j;
        if (i17Var != null) {
            cm.r(i17Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof pkb) {
                ((pkb) view).setScaled(false);
            } else if (view instanceof mkb) {
                ((mkb) view).setScaled(false);
            } else if (view instanceof r03) {
                ((r03) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(l03 l03Var) {
        this.l = l03Var;
        if (l03Var != null) {
            this.m = l03Var.n();
            this.n = this.l.s();
        }
    }

    public final void m(Activity activity) {
        int i = ztc.w0;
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
        this.y = new ld((byte) 16, (Context) activity, (Object) this);
        s3d s3dVar = new s3d(this.y);
        ld ldVar = this.y;
        jn0 jn0Var = this.t;
        jn0Var.h = s3dVar;
        jn0Var.i = ldVar;
        jn0Var.g = new oo9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ld ldVar2 = this.y;
        zz2 zz2Var = new zz2(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ldVar2, zz2Var);
        gfa gfaVar = new gfa(this, activity);
        this.z = gfaVar;
        gfaVar.setFocusable(false);
        this.y.addView(this.z, zdf.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        ep7.s1(this.r);
        this.I = ep7.d1().getInt("kbd_height", cm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        cm.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.o0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof pkb)) {
            return false;
        }
        Activity X = cm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        pkb pkbVar = (pkb) view;
        View view2 = this.h;
        if (view2 instanceof pkb) {
            ((pkb) view2).setScaled(false);
        } else if (view2 instanceof mkb) {
            ((mkb) view2).setScaled(false);
        } else if (view2 instanceof r03) {
            ((r03) view2).setScaled(false);
        }
        this.h = pkbVar;
        TLRPC.Document sticker = pkbVar.getSticker();
        goa stickerPath = pkbVar.getStickerPath();
        String V = ug7.V(pkbVar.getSticker(), null, Integer.valueOf(this.r));
        l03 l03Var = this.l;
        j(sticker, stickerPath, V, l03Var != null ? l03Var.I(false) : null, null, 0, pkbVar.H, pkbVar.getParentObject(), this.c0, 0);
        j03 j03Var = this.U;
        cm.r(j03Var);
        cm.g3(j03Var, 16L);
        pkbVar.setScaled(true);
        return true;
    }
}
