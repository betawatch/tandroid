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
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o54 extends LinearLayout implements kvb {
    public final nvb a;
    public final FrameLayout[] b;
    public final gf0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public mkc n;
    public yfc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {R.raw.topics_tabs, R.raw.topics_list, R.raw.topics_sidebar};
    public static final int[] E = {2131743582, 2131743583, 2131743579};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public o54(Context context, nvb nvbVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new gf0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = nvbVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            b7f.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new w0(this, i3, (byte) 6));
            addView(frameLayout, n0f.p(r5, i2, 1.0f, yt7.D1));
            this.b[i3] = frameLayout;
            gf0 gf0Var = new gf0(context);
            gf0Var.setImageDrawable(new d99(y[i3], ul.M(160.0f), ul.M(160.0f)));
            frameLayout.addView(gf0Var, n0f.d(yt7.p2, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = gf0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = s8f.b(context, 14.0f, svb.z6, true, null);
            int[] iArr = E;
            b.setText(fg6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(ul.M(10.0f), r5, ul.M(10.0f), r5);
            frameLayout2.addView(b, n0f.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(ul.M(10.0f), r5, ul.M(10.0f), r5);
            int M = ul.M(13.0f);
            int i4 = svb.Di;
            ShapeDrawable b0 = svb.b0(M, svb.w0(i4, nvbVar));
            mwb M2 = qwb.M(i4);
            frameLayout3.setBackground(b0);
            qwb.j(frameLayout3, b0, M2, null, nvbVar);
            frameLayout2.addView(frameLayout3, n0f.e(-2, 26, 17));
            TextView b2 = s8f.b(context, 14.0f, svb.g6, true, null);
            b2.setText(fg6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, n0f.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, n0f.e(-2, 26, 49));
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
            int i2 = svb.C6;
            nvb nvbVar = this.a;
            int f = qo2.f(this.f[i], svb.w0(i2, nvbVar), svb.w0(svb.Di, nvbVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                gf0[] gf0VarArr = this.c;
                gf0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                gf0VarArr[i].invalidate();
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.C6));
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
                    er8.t(frameLayoutArr[i2].animate().scaleX(f).scaleY(f).alpha(f), n63.h, 320L);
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
                ofFloat.addUpdateListener(new m54(this, r9, i, b));
                this.w.addListener(new ji2(this, (byte) 21));
                this.w.setInterpolator(n63.h);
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
            d99 y2 = this.c[i].getImageReceiver().y();
            if (y2 != null) {
                if (y2.p() > 0.8f) {
                    y2.P(false, 0.0f);
                }
                y2.D(true);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int max = Math.max(ul.M(48.0f), Math.min(ul.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - ul.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = ul.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(66.0f) + max, TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        try {
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
