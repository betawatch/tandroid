// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aa4 extends LinearLayout implements ypd {
    public final bqd a;
    public final FrameLayout[] b;
    public final vg0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public ege n;
    public zae r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {R.raw.topics_tabs, R.raw.topics_list, R.raw.topics_sidebar};
    public static final int[] H = {2131743434, 2131743435, 2131743431};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public aa4(Context context, bqd bqdVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new vg0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = bqdVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            y4h.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new v0(this, i3, (byte) 6));
            addView(frameLayout, hyg.p(r5, i2, 1.0f, q28.D1));
            this.b[i3] = frameLayout;
            vg0 vg0Var = new vg0(context);
            vg0Var.setImageDrawable(new qi9(y[i3], an.M(160.0f), an.M(160.0f)));
            frameLayout.addView(vg0Var, hyg.d(q28.p2, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = vg0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = q7h.b(context, 14.0f, fqd.t6, true, null);
            int[] iArr = H;
            b.setText(oo6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(an.M(10.0f), r5, an.M(10.0f), r5);
            frameLayout2.addView(b, hyg.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(an.M(10.0f), r5, an.M(10.0f), r5);
            int M = an.M(13.0f);
            int i4 = fqd.xi;
            ShapeDrawable Z = fqd.Z(M, fqd.u0(i4, bqdVar));
            drd M2 = hrd.M(i4);
            frameLayout3.setBackground(Z);
            hrd.j(frameLayout3, Z, M2, null, bqdVar);
            frameLayout2.addView(frameLayout3, hyg.e(-2, 26, 17));
            TextView b2 = q7h.b(context, 14.0f, fqd.a6, true, null);
            b2.setText(oo6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, hyg.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, hyg.e(-2, 26, 49));
            this.d[i3] = frameLayout2;
            this.e[i3] = frameLayout3;
            i3++;
            i = 3;
            i2 = -1;
            r5 = 0;
        }
        boolean z = r5;
        b(z ? 1 : 0, z);
    }

    public final void a() {
        for (int i = 0; i < 3; i++) {
            int i2 = fqd.w6;
            bqd bqdVar = this.a;
            int f = fr2.f(this.f[i], fqd.u0(i2, bqdVar), fqd.u0(fqd.xi, bqdVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                vg0[] vg0VarArr = this.c;
                vg0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                vg0VarArr[i].invalidate();
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.w6));
    }

    /* JADX WARN: Type inference failed for: r9v6, types: [float[], java.io.Serializable] */
    public final void b(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            byte b = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= 3) {
                    break;
                }
                float f = i2 != i ? 0.0f : 1.0f;
                FrameLayout[] frameLayoutArr = this.e;
                if (z) {
                    g09.u(frameLayoutArr[i2].animate().scaleX(f).scaleY(f).alpha(f), c93.h, 320L);
                } else {
                    frameLayoutArr[i2].animate().cancel();
                    frameLayoutArr[i2].setScaleX(f);
                    frameLayoutArr[i2].setScaleY(f);
                    frameLayoutArr[i2].setAlpha(f);
                }
                i2++;
            }
            float[] fArr = this.f;
            if (z) {
                ?? r9 = (float[]) fArr.clone();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new y94(this, (Serializable) r9, i, b));
                this.w.addListener(new pi2(this, (byte) 24));
                this.w.setInterpolator(c93.h);
                this.w.setDuration(320L);
                this.w.start();
            } else {
                int i3 = 0;
                while (i3 < 3) {
                    fArr[i3] = i3 == i ? 1.0f : 0.0f;
                    i3++;
                }
                a();
            }
            qi9 x = this.c[i].getImageReceiver().x();
            if (x != null) {
                if (x.p() > 0.8f) {
                    x.P(false, 0.0f);
                }
                x.D(true);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int max = Math.max(an.M(48.0f), Math.min(an.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - an.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = an.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(66.0f) + max, TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
