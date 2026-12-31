// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ucb extends View {
    public int a;
    public int b;
    public final Matrix c;
    public final Paint[] d;
    public final un e;
    public boolean f;
    public int h;
    public final Drawable[] n;
    public final float[] r;
    public boolean s;
    public final Paint w;
    private final Path x;
    public final a61 y;

    public ucb(Context context) {
        super(context);
        this.c = new Matrix();
        this.d = new Paint[]{new Paint(1), new Paint(1)};
        this.e = new un(this, 0L, 260L, t43.h);
        this.n = new Drawable[2];
        this.r = new float[2];
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new a61(this, 0.6f, 5.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(-1);
    }

    public final void a(boolean z, s8b s8bVar, boolean z2) {
        rcb rcbVar;
        this.s = z;
        this.f = true;
        if (s8bVar == null || (rcbVar = s8bVar.c.E0) == null) {
            this.f = false;
        } else {
            int i = rcbVar.a;
            un unVar = this.e;
            if (i == 1) {
                c(15.0f, R.drawable.msg_stories_closefriends);
                d(-7808710, -13781445);
                unVar.g(z2, !z2);
            } else if (i == 2) {
                c(17.33f, R.drawable.msg_folders_private);
                d(-3905294, -6923014);
                unVar.g(z2, !z2);
            } else if (i == 3) {
                c(17.33f, R.drawable.msg_folders_groups);
                d(-18621, -618956);
                unVar.g(z2, !z2);
            } else if (z) {
                c(17.33f, R.drawable.msg_folders_channels);
                d(-15292942, -15630089);
                unVar.g(z2, !z2);
            } else {
                this.f = false;
            }
        }
        setVisibility(this.f ? 0 : 8);
        invalidate();
    }

    public final void b(boolean z, e0d e0dVar, boolean z2) {
        this.s = z;
        this.f = true;
        if (e0dVar == null) {
            this.f = false;
        } else {
            boolean z3 = e0dVar.close_friends;
            un unVar = this.e;
            if (z3) {
                c(15.0f, R.drawable.msg_stories_closefriends);
                d(-7808710, -13781445);
                unVar.g(z2, true);
            } else if (e0dVar.contacts) {
                c(17.33f, R.drawable.msg_folders_private);
                d(-3905294, -6923014);
                unVar.g(z2, true);
            } else {
                if (!e0dVar.selected_contacts) {
                    if (z) {
                        ArrayList<ypc> arrayList = e0dVar.privacy;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            c(17.33f, R.drawable.msg_folders_channels);
                            d(-15292942, -15630089);
                            unVar.g(z2, true);
                        }
                    } else {
                        this.f = false;
                    }
                }
                c(17.33f, R.drawable.msg_folders_groups);
                d(-18621, -618956);
                unVar.g(z2, true);
            }
        }
        setVisibility(this.f ? 0 : 8);
        invalidate();
    }

    public final void c(float f, int i) {
        if (i == R.drawable.msg_stories_closefriends) {
            setContentDescription(rf6.M0(2131743946, null));
        } else if (i == R.drawable.msg_folders_private) {
            setContentDescription(rf6.M0(2131743944, null));
        } else if (i == R.drawable.msg_folders_groups) {
            setContentDescription(rf6.M0(2131743934, null));
        } else if (i == R.drawable.msg_folders_channels) {
            setContentDescription(rf6.M0(2131743942, null));
        }
        Drawable[] drawableArr = this.n;
        Drawable drawable = drawableArr[0];
        drawableArr[1] = drawable;
        float[] fArr = this.r;
        fArr[1] = fArr[0];
        if (drawable == null || i != this.h) {
            Resources resources = getContext().getResources();
            this.h = i;
            drawableArr[0] = resources.getDrawable(i).mutate();
            drawableArr[0].setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            fArr[0] = pm.O(f);
            invalidate();
        }
    }

    public final void d(int i, int i2) {
        Paint[] paintArr = this.d;
        paintArr[1].setShader(paintArr[0].getShader());
        if (this.a == i && this.b == i2) {
            return;
        }
        float M = pm.M(23.0f);
        this.a = i;
        this.b = i2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        Matrix matrix = this.c;
        matrix.reset();
        matrix.postTranslate(0.0f, pm.M(8.0f));
        linearGradient.setLocalMatrix(matrix);
        paintArr[0].setShader(linearGradient);
        invalidate();
    }

    public float getCenterX() {
        return (getWidth() / 2.0f) + getX() + (this.s ? 0 : pm.M(14.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        char c;
        float f2;
        if (this.f) {
            float O = this.s ? 0.0f : pm.O(7.0f);
            float O2 = this.s ? pm.O(43.0f) : pm.O(23.66f);
            float O3 = pm.O(23.66f);
            RectF rectF = pm.P;
            rectF.set(vp1.x(getWidth(), O2, 2.0f, O), (getHeight() - O3) / 2.0f, of4.y(getWidth(), O2, 2.0f, O), (getHeight() + O3) / 2.0f);
            float a = this.y.a(0.075f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = this.e.f(false, 0.0f);
            Paint[] paintArr = this.d;
            if (f3 > 0.0f) {
                paintArr[1].setAlpha(ws7.d4);
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paintArr[1]);
            }
            if (f3 < 1.0f) {
                paintArr[0].setAlpha((int) ((1.0f - f3) * 255.0f));
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paintArr[0]);
            }
            float abs = Math.abs(f3 - 0.5f) + 0.5f;
            Drawable[] drawableArr = this.n;
            Drawable drawable = drawableArr[1];
            float[] fArr = this.r;
            if (drawable == null || f3 <= 0.5f) {
                f = 0.5f;
                c = 0;
                f2 = 12.0f;
            } else {
                float O4 = this.s ? pm.O(14.66f) + rectF.left : rectF.centerX();
                Drawable drawable2 = drawableArr[1];
                int x = (int) loa.x(fArr[1], 2.0f, abs, O4);
                float centerY = rectF.centerY();
                float f4 = (fArr[1] / 2.0f) * abs;
                f = 0.5f;
                c = 0;
                f2 = 12.0f;
                drawable2.setBounds(x, (int) (centerY - f4), (int) (f4 + O4), (int) c50.B(fArr[1], 2.0f, abs, rectF.centerY()));
                drawableArr[1].draw(canvas);
            }
            if (drawableArr[c] != null && f3 <= f) {
                float O5 = this.s ? pm.O(14.66f) + rectF.left : rectF.centerX();
                Drawable drawable3 = drawableArr[c];
                int x2 = (int) loa.x(fArr[c], 2.0f, abs, O5);
                float centerY2 = rectF.centerY();
                float f5 = (fArr[c] / 2.0f) * abs;
                drawable3.setBounds(x2, (int) (centerY2 - f5), (int) (f5 + O5), (int) c50.B(fArr[c], 2.0f, abs, rectF.centerY()));
                drawableArr[c].draw(canvas);
            }
            if (this.s) {
                this.x.rewind();
                this.x.moveTo(rectF.right - pm.O(15.66f), rectF.centerY() - pm.O(1.33f));
                this.x.lineTo(rectF.right - pm.O(f2), pm.O(2.33f) + rectF.centerY());
                this.x.lineTo(rectF.right - pm.O(8.16f), rectF.centerY() - pm.O(1.33f));
                float O6 = pm.O(1.33f);
                Paint paint = this.w;
                paint.setStrokeWidth(O6);
                canvas.drawPath(this.x, paint);
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.y.c(z);
    }
}
