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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e72 extends zc9 implements um5 {
    public Drawable a;
    public final Drawable c;
    public final t62 d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout f;
    private final Path b = new Path();
    public int e = -1;

    public e72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, t62 t62Var) {
        this.f = chatAttachAlertPhotoLayout;
        this.d = t62Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(R.drawable.camera).mutate();
    }

    @Override // um5
    public final void a(nkb nkbVar, RectF rectF) {
        h(null, this.d, nkbVar, rectF);
    }

    @Override // um5
    public final void e(Canvas canvas, RectF rectF) {
        h(canvas, this.d, null, rectF);
    }

    @Override // zc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        h(canvas, recyclerView, null, null);
    }

    public final void h(Canvas canvas, RecyclerView recyclerView, nkb nkbVar, RectF rectF) {
        int top;
        d72 d72Var;
        d72 d72Var2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        boolean z = chatAttachAlertPhotoLayout.p0;
        boolean z2 = (!z || canvas == null || rectF == null) ? false : true;
        if ((!z2 && (z || chatAttachAlertPhotoLayout.n0)) || !chatAttachAlertPhotoLayout.S.e || chatAttachAlertPhotoLayout.a1 || chatAttachAlertPhotoLayout.b1) {
            if (nkbVar != null) {
                nkbVar.b = true;
                return;
            }
            return;
        }
        pd9 L = recyclerView.L(0);
        if (L != null) {
            top = L.a.getTop();
        } else {
            L = recyclerView.L(chatAttachAlertPhotoLayout.Y0);
            if (L == null) {
                if (nkbVar != null) {
                    nkbVar.b = true;
                    return;
                }
                return;
            }
            top = (L.a.getTop() - pl.M(2.0f)) - chatAttachAlertPhotoLayout.W0;
        }
        int left = L.a.getLeft();
        int i = chatAttachAlertPhotoLayout.W0;
        int i2 = left + i;
        int M = pl.M(2.0f) + (i << 1) + top;
        if (nkbVar != null) {
            nkbVar.a(left);
            nkbVar.a(top);
            nkbVar.a(i2);
            nkbVar.a(M);
        }
        if (rectF == null || rectF.intersects(left, top, i2, M)) {
            Drawable drawable = this.c;
            if (nkbVar != null) {
                nkbVar.b(this.a != null && ((d72Var2 = chatAttachAlertPhotoLayout.e0) == null || !d72Var2.isInited() || chatAttachAlertPhotoLayout.c0));
                nkbVar.b(chatAttachAlertPhotoLayout.e0 != null);
                nkbVar.b(drawable != null);
            }
            if (canvas != null) {
                float M2 = pl.M(16.0f);
                this.b.rewind();
                float f = left;
                float f2 = top;
                this.b.addRoundRect(f, f2, i2 + M2, M + M2, M2, M2, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.b);
                Drawable drawable2 = this.a;
                if (z2) {
                    if (drawable2 != null) {
                        drawable2.setBounds(left, top, i2, M);
                        this.a.draw(canvas);
                    }
                    canvas.restore();
                    return;
                }
                if (drawable2 != null && ((d72Var = chatAttachAlertPhotoLayout.e0) == null || !d72Var.isInited() || chatAttachAlertPhotoLayout.c0)) {
                    this.a.setBounds(left, top, i2, M);
                    this.a.draw(canvas);
                }
                d72 d72Var3 = chatAttachAlertPhotoLayout.e0;
                if (d72Var3 != null) {
                    if (rectF != null) {
                        this.e = chatAttachAlertPhotoLayout.d.M4;
                        if (d72Var3.isInited() && !chatAttachAlertPhotoLayout.c0) {
                            TextureView textureView = chatAttachAlertPhotoLayout.e0.getTextureView();
                            if (!canvas.isHardwareAccelerated() || !i() || textureView == null || !textureView.isAvailable() || textureView.getWidth() <= 0 || textureView.getHeight() <= 0) {
                                Drawable drawable3 = this.a;
                                if (drawable3 != null) {
                                    drawable3.setBounds(left, top, i2, M);
                                    this.a.draw(canvas);
                                }
                            } else {
                                canvas.save();
                                canvas.clipRect(left, top, i2, M);
                                canvas.translate(textureView.getLeft() + left, textureView.getTop() + top);
                                textureView.draw(canvas);
                                canvas.restore();
                            }
                        }
                    } else {
                        d72Var3.b = true;
                        canvas.save();
                        canvas.clipRect(left, top, i2, M);
                        canvas.translate(f, f2);
                        chatAttachAlertPhotoLayout.e0.draw(canvas);
                        canvas.restore();
                        chatAttachAlertPhotoLayout.e0.b = false;
                    }
                }
                if (drawable != null) {
                    int M3 = pl.M(24.0f);
                    int x = x07.x(7.0f, i2, M3);
                    int M4 = pl.M(7.0f) + top;
                    drawable.setBounds(x, M4, x + M3, M3 + M4);
                    drawable.draw(canvas);
                }
                canvas.restore();
                if (Build.VERSION.SDK_INT < 26) {
                    chatAttachAlertPhotoLayout.Q.invalidate();
                }
            }
        }
    }

    public final boolean i() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        if (x22Var.H4 == null || chatAttachAlertPhotoLayout.e0 == null || chatAttachAlertPhotoLayout.c0 || chatAttachAlertPhotoLayout.n0 || chatAttachAlertPhotoLayout.p0 || x22Var.g3 || x22Var.N) {
            return false;
        }
        return (x22Var.H1 == chatAttachAlertPhotoLayout || x22Var.I1 == chatAttachAlertPhotoLayout) && f25.f().a;
    }

    public final void j() {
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
        t62 t62Var = chatAttachAlertPhotoLayout.Q;
        if (t62Var != null) {
            t62Var.invalidate();
        }
    }
}
