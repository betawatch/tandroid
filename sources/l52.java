// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.TextureView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l52 extends j89 implements jk5 {
    public Drawable a;
    public final Drawable c;
    public final a52 d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout f;
    private final Path b = new Path();
    public int e = -1;

    public l52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, a52 a52Var) {
        this.f = chatAttachAlertPhotoLayout;
        this.d = a52Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(R.drawable.camera).mutate();
    }

    @Override // jk5
    public final void b(lcb lcbVar, RectF rectF) {
        i(null, this.d, lcbVar, rectF);
    }

    @Override // jk5
    public final void e(Canvas canvas, RectF rectF) {
        i(canvas, this.d, null, rectF);
    }

    @Override // j89
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        i(canvas, recyclerView, null, null);
    }

    public final TextureView h(Canvas canvas) {
        TextureView textureView = this.f.h0.getTextureView();
        if (!canvas.isHardwareAccelerated() || !l() || textureView == null || !textureView.isAvailable() || textureView.getWidth() <= 0 || textureView.getHeight() <= 0) {
            return null;
        }
        return textureView;
    }

    public final void i(Canvas canvas, RecyclerView recyclerView, lcb lcbVar, RectF rectF) {
        int top;
        k52 k52Var;
        k52 k52Var2;
        Canvas canvas2 = canvas;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        b12 b12Var = chatAttachAlertPhotoLayout.b1;
        boolean z = chatAttachAlertPhotoLayout.s0;
        boolean z2 = (!z || canvas2 == null || rectF == null) ? false : true;
        if ((!z2 && (z || chatAttachAlertPhotoLayout.q0)) || !chatAttachAlertPhotoLayout.V.e || chatAttachAlertPhotoLayout.j1 || chatAttachAlertPhotoLayout.k1) {
            if (lcbVar != null) {
                lcbVar.b = true;
                return;
            }
            return;
        }
        if (chatAttachAlertPhotoLayout.C0()) {
            if (lcbVar != null) {
                lcbVar.b = true;
                return;
            }
            return;
        }
        z89 N = recyclerView.N(0);
        if (N != null) {
            top = N.a.getTop();
        } else {
            N = recyclerView.N(chatAttachAlertPhotoLayout.a1);
            if (N == null) {
                if (lcbVar != null) {
                    lcbVar.b = true;
                    return;
                }
                return;
            }
            top = (N.a.getTop() - b12Var.b) - chatAttachAlertPhotoLayout.Z0;
        }
        int i = top;
        int left = N.a.getLeft();
        int i2 = chatAttachAlertPhotoLayout.Z0;
        int i3 = left + i2;
        int i4 = (i2 << 1) + i + b12Var.b;
        if (lcbVar != null) {
            lcbVar.a(left);
            lcbVar.a(i);
            lcbVar.a(i3);
            lcbVar.a(i4);
        }
        if (rectF == null || rectF.intersects(left, i, i3, i4)) {
            Drawable drawable = this.c;
            if (lcbVar != null) {
                lcbVar.b(this.a != null && ((k52Var2 = chatAttachAlertPhotoLayout.h0) == null || !k52Var2.isInited() || chatAttachAlertPhotoLayout.f0));
                lcbVar.b(chatAttachAlertPhotoLayout.h0 != null);
                lcbVar.b(drawable != null);
            }
            if (canvas2 != null) {
                float M = pm.M(16.0f);
                this.b.rewind();
                float f = left;
                float f2 = i;
                this.b.addRoundRect(f, f2, i3 + M, i4 + M, M, M, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.b);
                Drawable drawable2 = this.a;
                if (z2) {
                    if (drawable2 != null) {
                        drawable2.setBounds(left, i, i3, i4);
                        this.a.draw(canvas2);
                    }
                    canvas2.restore();
                    return;
                }
                if (drawable2 != null && ((k52Var = chatAttachAlertPhotoLayout.h0) == null || !k52Var.isInited() || chatAttachAlertPhotoLayout.f0)) {
                    this.a.setBounds(left, i, i3, i4);
                    this.a.draw(canvas2);
                }
                k52 k52Var3 = chatAttachAlertPhotoLayout.h0;
                if (k52Var3 != null) {
                    if (rectF != null) {
                        this.e = chatAttachAlertPhotoLayout.d.P4;
                        if (k52Var3.isInited() && !chatAttachAlertPhotoLayout.f0) {
                            TextureView h = h(canvas);
                            if (h == null) {
                                Drawable drawable3 = this.a;
                                if (drawable3 != null) {
                                    drawable3.setBounds(left, i, i3, i4);
                                    this.a.draw(canvas2);
                                }
                            } else {
                                j(canvas2, f, f2, i3 - left, i4 - i, h);
                            }
                        }
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                        j(canvas2, f, f2, i3 - left, i4 - i, null);
                    }
                }
                if (drawable != null) {
                    int M2 = pm.M(24.0f);
                    int B = tm6.B(7.0f, i3, M2);
                    int M3 = pm.M(7.0f) + i;
                    drawable.setBounds(B, M3, B + M2, M2 + M3);
                    drawable.draw(canvas2);
                }
                canvas2.restore();
                if (Build.VERSION.SDK_INT < 26) {
                    chatAttachAlertPhotoLayout.T.invalidate();
                }
            }
        }
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, TextureView textureView) {
        canvas.save();
        canvas.clipRect(f, f2, f + f3, f2 + f4);
        canvas.translate(f, f2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        int width = chatAttachAlertPhotoLayout.h0.getWidth();
        int height = chatAttachAlertPhotoLayout.h0.getHeight();
        if (width > 0 && height > 0) {
            float f5 = width;
            if (f5 != f3 || height != f4) {
                canvas.scale(f3 / f5, f4 / height);
            }
        }
        if (textureView != null) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            textureView.draw(canvas);
        } else {
            k52 k52Var = chatAttachAlertPhotoLayout.h0;
            k52Var.b = true;
            k52Var.draw(canvas);
            chatAttachAlertPhotoLayout.h0.b = false;
        }
        canvas.restore();
    }

    public final void k(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        float f5 = f + f3;
        float f6 = f2 + f4;
        float M = pm.M(16.0f);
        this.b.rewind();
        this.b.addRoundRect(f, f2, f5 + M, f6 + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        k52 k52Var = chatAttachAlertPhotoLayout.h0;
        boolean z2 = false;
        boolean z3 = k52Var != null && k52Var.isInited() && !chatAttachAlertPhotoLayout.f0 && chatAttachAlertPhotoLayout.h0.getWidth() > 0;
        if (z && chatAttachAlertPhotoLayout.h0 != null) {
            this.e = chatAttachAlertPhotoLayout.d.P4;
        }
        TextureView h = (z && z3) ? h(canvas) : null;
        if (!z) {
            z2 = z3;
        } else if (h != null) {
            z2 = true;
        }
        Drawable drawable = this.a;
        if (drawable != null && !z2) {
            drawable.setBounds((int) f, (int) f2, (int) Math.ceil(f5), (int) Math.ceil(f6));
            this.a.draw(canvas);
        }
        if (z2) {
            j(canvas, f, f2, f3, f4, h);
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            int M2 = pm.M(24.0f);
            int M3 = (int) ((f5 - pm.M(7.0f)) - M2);
            int M4 = (int) (pm.M(7.0f) + f2);
            drawable2.setBounds(M3, M4, M3 + M2, M2 + M4);
            drawable2.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean l() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (f12Var.K4 == null || chatAttachAlertPhotoLayout.h0 == null || chatAttachAlertPhotoLayout.f0 || chatAttachAlertPhotoLayout.q0 || chatAttachAlertPhotoLayout.s0 || f12Var.j3 || f12Var.Q) {
            return false;
        }
        return (f12Var.K1 == chatAttachAlertPhotoLayout || f12Var.L1 == chatAttachAlertPhotoLayout) && n15.f().a;
    }

    public final void m() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        if (bitmap != null) {
            this.a = new BitmapDrawable(chatAttachAlertPhotoLayout.getContext().getResources(), bitmap);
        } else {
            this.a = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(R.drawable.icplaceholder).mutate();
        }
        a52 a52Var = chatAttachAlertPhotoLayout.T;
        if (a52Var != null) {
            a52Var.invalidate();
        }
    }
}
