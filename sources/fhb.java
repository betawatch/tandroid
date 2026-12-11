// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class fhb extends FrameLayout implements xn4 {
    public final ehb a;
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
    public xkc x;
    public xkc y;

    public fhb(Activity activity) {
        super(activity);
        ehb ehbVar = new ehb(this, activity);
        this.a = ehbVar;
        final byte b = 0;
        ehbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setTextColor(-1);
        textView.setText(jh6.M0(2131744204, null));
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ehbVar.addView(frameLayout, b1f.s(-2, -1, ru7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: dhb
            public final /* synthetic */ fhb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                fhb fhbVar = this.b;
                switch (b3) {
                    case 0:
                        fhbVar.b(-1);
                        break;
                    case 1:
                        fhbVar.b(0);
                        break;
                    default:
                        fhbVar.b(1);
                        break;
                }
            }
        });
        n7f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setTextColor(-1);
        textView2.setText(jh6.M0(2131744158, null));
        frameLayout2.addView(textView2, b1f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ehbVar.addView(frameLayout2, b1f.s(-2, -1, ru7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: dhb
            public final /* synthetic */ fhb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                fhb fhbVar = this.b;
                switch (b3) {
                    case 0:
                        fhbVar.b(-1);
                        break;
                    case 1:
                        fhbVar.b(0);
                        break;
                    default:
                        fhbVar.b(1);
                        break;
                }
            }
        });
        n7f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(am.o());
        textView3.setTextColor(-1);
        textView3.setText(jh6.M0(2131744023, null));
        frameLayout3.addView(textView3, b1f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ehbVar.addView(frameLayout3, b1f.t(-2, -1, ru7.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: dhb
            public final /* synthetic */ fhb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                fhb fhbVar = this.b;
                switch (b32) {
                    case 0:
                        fhbVar.b(-1);
                        break;
                    case 1:
                        fhbVar.b(0);
                        break;
                    default:
                        fhbVar.b(1);
                        break;
                }
            }
        });
        n7f.a(frameLayout3);
        addView(ehbVar, b1f.e(-2, -1, ru7.x1));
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
        ofFloat.addUpdateListener(new oaa(this, (byte) 27));
        this.w.setDuration(320L);
        this.w.setInterpolator(r63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            xkc xkcVar = this.x;
            if (xkcVar != null) {
                xkcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((yib) this).E.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, xn4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // xn4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(vo2.f(f, -1, -16777216));
        this.e.setTextColor(vo2.f(f, -1, -16777216));
        this.h.setTextColor(vo2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(xkc xkcVar) {
        this.x = xkcVar;
    }

    public void setOnSwitchingModeListener(xkc xkcVar) {
        this.y = xkcVar;
    }
}
