// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class reb extends FrameLayout implements hn4 {
    public final qeb a;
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
    public pic x;
    public pic y;

    public reb(Activity activity) {
        super(activity);
        qeb qebVar = new qeb(this, activity);
        this.a = qebVar;
        final byte b = 0;
        qebVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setTextColor(-1);
        textView.setText(of6.M0(2131744271, null));
        frameLayout.addView(textView, sye.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qebVar.addView(frameLayout, sye.s(-2, -1, ds7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: peb
            public final /* synthetic */ reb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                reb rebVar = this.b;
                switch (b3) {
                    case 0:
                        rebVar.b(-1);
                        break;
                    case 1:
                        rebVar.b(0);
                        break;
                    default:
                        rebVar.b(1);
                        break;
                }
            }
        });
        d5f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setTextColor(-1);
        textView2.setText(of6.M0(2131744225, null));
        frameLayout2.addView(textView2, sye.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qebVar.addView(frameLayout2, sye.s(-2, -1, ds7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: peb
            public final /* synthetic */ reb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                reb rebVar = this.b;
                switch (b3) {
                    case 0:
                        rebVar.b(-1);
                        break;
                    case 1:
                        rebVar.b(0);
                        break;
                    default:
                        rebVar.b(1);
                        break;
                }
            }
        });
        d5f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ol.o());
        textView3.setTextColor(-1);
        textView3.setText(of6.M0(2131744090, null));
        frameLayout3.addView(textView3, sye.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qebVar.addView(frameLayout3, sye.t(-2, -1, ds7.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: peb
            public final /* synthetic */ reb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                reb rebVar = this.b;
                switch (b32) {
                    case 0:
                        rebVar.b(-1);
                        break;
                    case 1:
                        rebVar.b(0);
                        break;
                    default:
                        rebVar.b(1);
                        break;
                }
            }
        });
        d5f.a(frameLayout3);
        addView(qebVar, sye.e(-2, -1, ds7.x1));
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
        ofFloat.addUpdateListener(new cja(this, (byte) 21));
        this.w.setDuration(320L);
        this.w.setInterpolator(j63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            pic picVar = this.x;
            if (picVar != null) {
                picVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((kgb) this).E.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, hn4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // hn4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(lo2.f(f, -1, -16777216));
        this.e.setTextColor(lo2.f(f, -1, -16777216));
        this.h.setTextColor(lo2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(pic picVar) {
        this.x = picVar;
    }

    public void setOnSwitchingModeListener(pic picVar) {
        this.y = picVar;
    }
}
