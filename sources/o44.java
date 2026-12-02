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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class o44 extends LinearLayout implements xsb {
    public final atb a;
    public final FrameLayout[] b;
    public final ne0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public vhc n;
    public hdc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {R.raw.topics_tabs, R.raw.topics_list, R.raw.topics_sidebar};
    public static final int[] E = {2131743627, 2131743628, 2131743624};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public o44(Context context, atb atbVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new ne0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = atbVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            g4f.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new w0(this, i3, (byte) 6));
            addView(frameLayout, vxe.p(r5, i2, 1.0f, or7.D1));
            this.b[i3] = frameLayout;
            ne0 ne0Var = new ne0(context);
            ne0Var.setImageDrawable(new t69(y[i3], gl.M(160.0f), gl.M(160.0f)));
            frameLayout.addView(ne0Var, vxe.d(or7.p2, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = ne0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = v5f.b(context, 14.0f, etb.z6, true, null);
            int[] iArr = E;
            b.setText(ue6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(gl.M(10.0f), r5, gl.M(10.0f), r5);
            frameLayout2.addView(b, vxe.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(gl.M(10.0f), r5, gl.M(10.0f), r5);
            int M = gl.M(13.0f);
            int i4 = etb.Fi;
            ShapeDrawable b0 = etb.b0(M, etb.v0(i4, atbVar));
            ytb M2 = cub.M(i4);
            frameLayout3.setBackground(b0);
            cub.j(frameLayout3, b0, M2, null, atbVar);
            frameLayout2.addView(frameLayout3, vxe.e(-2, 26, 17));
            TextView b2 = v5f.b(context, 14.0f, etb.g6, true, null);
            b2.setText(ue6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, vxe.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, vxe.e(-2, 26, 49));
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
            int i2 = etb.C6;
            atb atbVar = this.a;
            int f = yn2.f(this.f[i], etb.v0(i2, atbVar), etb.v0(etb.Fi, atbVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                ne0[] ne0VarArr = this.c;
                ne0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                ne0VarArr[i].invalidate();
            }
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.C6));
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
                    zo8.t(frameLayoutArr[i2].animate().scaleX(f).scaleY(f).alpha(f), q53.h, 320L);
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
                ofFloat.addUpdateListener(new m44(this, r9, i, b));
                this.w.addListener(new rh2(this, (byte) 21));
                this.w.setInterpolator(q53.h);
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
            t69 y2 = this.c[i].getImageReceiver().y();
            if (y2 != null) {
                if (y2.o() > 0.8f) {
                    y2.O(false, 0.0f);
                }
                y2.C(true);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int max = Math.max(gl.M(48.0f), Math.min(gl.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - gl.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = gl.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(66.0f) + max, TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        try {
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
