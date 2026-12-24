// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class blb extends FrameLayout implements mo4 {
    public final alb a;
    public final FrameLayout b;
    public final TextView c;
    public final FrameLayout d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public float n;
    public float r;
    public int s;
    public ValueAnimator w;
    public cqc x;
    public cqc y;

    public blb(Activity activity) {
        super(activity);
        alb albVar = new alb(this, activity);
        this.a = albVar;
        final byte b = 0;
        albVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(-1);
        textView.setText(wi6.M0(2131744109, null));
        frameLayout.addView(textView, n6f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        albVar.addView(frameLayout, n6f.s(-2, -1, xw7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: zkb
            public final /* synthetic */ blb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                blb blbVar = this.b;
                switch (b3) {
                    case 0:
                        blbVar.b(-1);
                        break;
                    case 1:
                        blbVar.b(0);
                        break;
                    default:
                        blbVar.b(1);
                        break;
                }
            }
        });
        bdf.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(-1);
        textView2.setText(wi6.M0(2131744063, null));
        frameLayout2.addView(textView2, n6f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        albVar.addView(frameLayout2, n6f.s(-2, -1, xw7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: zkb
            public final /* synthetic */ blb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                blb blbVar = this.b;
                switch (b3) {
                    case 0:
                        blbVar.b(-1);
                        break;
                    case 1:
                        blbVar.b(0);
                        break;
                    default:
                        blbVar.b(1);
                        break;
                }
            }
        });
        bdf.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(-1);
        textView3.setText(wi6.M0(2131743928, null));
        frameLayout3.addView(textView3, n6f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        albVar.addView(frameLayout3, n6f.t(-2, -1, xw7.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: zkb
            public final /* synthetic */ blb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                blb blbVar = this.b;
                switch (b32) {
                    case 0:
                        blbVar.b(-1);
                        break;
                    case 1:
                        blbVar.b(0);
                        break;
                    default:
                        blbVar.b(1);
                        break;
                }
            }
        });
        bdf.a(frameLayout3);
        addView(albVar, n6f.e(-2, -1, xw7.x1));
    }

    public final void a(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, i);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new bca(this, (byte) 28));
        this.w.setDuration(320L);
        this.w.setInterpolator(a73.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            cqc cqcVar = this.x;
            if (cqcVar != null) {
                cqcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((umb) this).E.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, mo4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // mo4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(fp2.f(f, -1, -16777216));
        this.e.setTextColor(fp2.f(f, -1, -16777216));
        this.h.setTextColor(fp2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(cqc cqcVar) {
        this.x = cqcVar;
    }

    public void setOnSwitchingModeListener(cqc cqcVar) {
        this.y = cqcVar;
    }
}
