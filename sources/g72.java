// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g72 extends zc9 {
    public int d;
    public int n;
    public final /* synthetic */ ChatAttachAlertPhotoLayout r;
    public final Paint a = new Paint();
    public final Paint b = new Paint();
    public float[] c = new float[64];
    public float[] e = new float[32];
    public int[] f = new int[16];
    public float[] h = new float[32];

    public g72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.r = chatAttachAlertPhotoLayout;
    }

    @Override // zc9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float[] fArr;
        int h;
        x22 x22Var = this.r.d;
        float f = x22Var.q4 ? x22Var.r4 : Float.NaN;
        float width = recyclerView.getWidth();
        float height = recyclerView.getHeight();
        if (Float.isNaN(f) || f >= height) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt instanceof dd8) {
                    ((dd8) childAt).setSquareFilledByGrid(false);
                }
            }
            return;
        }
        int i2 = x22Var.f4;
        Paint paint = this.a;
        paint.setColor(i2);
        this.d = 0;
        int childCount2 = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = recyclerView.getChildAt(i3);
            if (childAt2 instanceof dd8) {
                dd8 dd8Var = (dd8) childAt2;
                float x = childAt2.getX();
                float y = childAt2.getY();
                float width2 = x + childAt2.getWidth();
                float width3 = childAt2.getWidth() + y;
                zc8 zc8Var = dd8Var.a;
                b66 b66Var = dd8Var.b;
                boolean z = dd8Var.E && dd8Var.getVisibility() == 0 && dd8Var.getAlpha() == 1.0f && dd8Var.getScaleX() == 1.0f && dd8Var.getScaleY() == 1.0f && b66Var.getVisibility() == 0 && b66Var.getAlpha() == 1.0f && b66Var.getScaleX() == 1.0f && b66Var.getScaleY() == 1.0f && b66Var.getTranslationX() == 0.0f && b66Var.getTranslationY() == 0.0f && zc8Var.getVisibility() == 0 && zc8Var.getAlpha() == 1.0f && zc8Var.getLeft() == 0 && zc8Var.getTop() == 0 && zc8Var.getWidth() >= dd8Var.getWidth() && zc8Var.getHeight() >= dd8Var.getWidth();
                int gridSquareColor = z ? 0 : dd8Var.getGridSquareColor();
                dd8Var.setSquareFilledByGrid(gridSquareColor != 0);
                if (z || gridSquareColor != 0) {
                    if (childAt2.getClipToOutline()) {
                        y += pl.M(16.0f);
                    }
                    float max = Math.max(y, f);
                    float min = Math.min(width3, height);
                    if (min > max && width2 > x) {
                        if (gridSquareColor != 0) {
                            Paint paint2 = this.b;
                            paint2.setColor(gridSquareColor);
                            canvas.drawRect(x, y, width2, Math.min(width3, height), paint2);
                        }
                        float[] fArr2 = this.c;
                        int i4 = (this.d + 1) << 2;
                        if (fArr2.length < i4) {
                            fArr2 = Arrays.copyOf(fArr2, Math.max(i4, fArr2.length << 1));
                        }
                        this.c = fArr2;
                        int i5 = this.d;
                        int i6 = i5 << 2;
                        fArr2[i6] = x;
                        fArr2[i6 + 1] = max;
                        fArr2[i6 + 2] = width2;
                        fArr2[i6 + 3] = min;
                        this.d = i5 + 1;
                    }
                }
            }
        }
        int i7 = this.d;
        if (i7 == 0) {
            canvas.drawRect(0.0f, f, width, height, paint);
            return;
        }
        float[] fArr3 = this.e;
        int i8 = i7 << 1;
        if (fArr3.length < i8) {
            fArr3 = Arrays.copyOf(fArr3, Math.max(i8, fArr3.length << 1));
        }
        this.e = fArr3;
        float f2 = Float.MAX_VALUE;
        float f3 = -3.4028235E38f;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = this.d;
            fArr = this.e;
            if (i9 >= i11) {
                break;
            }
            int i12 = i10 + 1;
            float[] fArr4 = this.c;
            int i13 = i9 << 2;
            int i14 = i13 + 1;
            fArr[i10] = fArr4[i14];
            i10 += 2;
            int i15 = i13 + 3;
            fArr[i12] = fArr4[i15];
            f2 = Math.min(f2, fArr4[i14]);
            f3 = Math.max(f3, this.c[i15]);
            i9++;
        }
        Arrays.sort(fArr, 0, i10);
        if (f2 > f) {
            canvas.drawRect(0.0f, f, width, f2 + 1.0f, paint);
        }
        if (f3 < height) {
            canvas.drawRect(0.0f, f3 - 1.0f, width, height, paint);
            width = width;
        }
        this.n = 0;
        int i16 = 0;
        while (true) {
            int i17 = i16 + 1;
            if (i17 >= i10) {
                break;
            }
            float[] fArr5 = this.e;
            float f4 = fArr5[i16];
            float f5 = fArr5[i17];
            if (f5 > f4 && (h = h(f4, f5)) != 0) {
                float f6 = 0.0f;
                int i18 = 0;
                while (i18 <= h) {
                    float f7 = i18 < h ? this.c[this.f[i18] << 2] : width;
                    if (f7 > f6) {
                        float f8 = f6 == 0.0f ? 0.0f : f6 - 1.0f;
                        float f9 = f7 < width ? f7 + 1.0f : width;
                        int i19 = 0;
                        while (true) {
                            int i20 = this.n;
                            float[] fArr6 = this.h;
                            if (i19 < i20) {
                                int i21 = i19 << 2;
                                if (fArr6[i21] == f8 && fArr6[i21 + 1] == f9 && fArr6[i21 + 2] <= f4) {
                                    fArr6[i21 + 3] = f5;
                                    break;
                                }
                                i19++;
                            } else {
                                int i22 = (i20 + 1) << 2;
                                if (fArr6.length < i22) {
                                    fArr6 = Arrays.copyOf(fArr6, Math.max(i22, fArr6.length << 1));
                                }
                                this.h = fArr6;
                                int i23 = this.n;
                                int i24 = i23 << 2;
                                fArr6[i24] = f8;
                                fArr6[i24 + 1] = f9;
                                fArr6[i24 + 2] = f4;
                                fArr6[i24 + 3] = f5;
                                this.n = i23 + 1;
                            }
                        }
                    }
                    if (i18 < h) {
                        f6 = Math.max(f6, this.c[(this.f[i18] << 2) + 2]);
                    }
                    i18++;
                }
                int i25 = 0;
                for (int i26 = 0; i26 < this.n; i26++) {
                    float[] fArr7 = this.h;
                    int i27 = i26 << 2;
                    float f10 = fArr7[i27 + 3];
                    if (f10 < f5) {
                        canvas.drawRect(fArr7[i27], fArr7[i27 + 2], fArr7[i27 + 1], f10, paint);
                    } else {
                        if (i25 != i26) {
                            System.arraycopy(fArr7, i27, fArr7, i25 << 2, 4);
                        }
                        i25++;
                    }
                }
                this.n = i25;
            }
            i16 = i17;
        }
        for (int i28 = 0; i28 < this.n; i28++) {
            float[] fArr8 = this.h;
            int i29 = i28 << 2;
            canvas.drawRect(fArr8[i29], fArr8[i29 + 2], fArr8[i29 + 1], fArr8[i29 + 3], paint);
        }
        int i30 = 0;
        while (true) {
            int i31 = i30 + 1;
            if (i31 >= i10) {
                return;
            }
            float[] fArr9 = this.e;
            float f11 = fArr9[i30];
            float f12 = fArr9[i31];
            if (f12 > f11 && h(f11, f12) == 0) {
                float f13 = width;
                canvas.drawRect(0.0f, f11 - 1.0f, f13, f12 + 1.0f, paint);
                width = f13;
            }
            i30 = i31;
        }
    }

    public final int h(float f, float f2) {
        int i = 0;
        for (int i2 = 0; i2 < this.d; i2++) {
            float[] fArr = this.c;
            int i3 = i2 << 2;
            if (fArr[i3 + 1] <= f && fArr[i3 + 3] >= f2) {
                int[] iArr = this.f;
                int i4 = i + 1;
                if (iArr.length < i4) {
                    iArr = Arrays.copyOf(iArr, Math.max(i4, iArr.length << 1));
                }
                this.f = iArr;
                while (i > 0) {
                    float[] fArr2 = this.c;
                    int[] iArr2 = this.f;
                    int i5 = iArr2[i - 1];
                    if (fArr2[i5 << 2] <= fArr2[i3]) {
                        break;
                    }
                    iArr2[i] = i5;
                    i--;
                }
                this.f[i] = i2;
                i = i4;
            }
        }
        return i;
    }
}
