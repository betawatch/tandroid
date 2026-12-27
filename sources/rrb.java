// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class rrb extends FrameLayout implements et4 {
    public final qrb a;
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
    public ege x;
    public ege y;

    public rrb(Activity activity) {
        super(activity);
        qrb qrbVar = new qrb(this, activity);
        this.a = qrbVar;
        final byte b = 0;
        qrbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(-1);
        textView.setText(oo6.M0(2131744081, null));
        frameLayout.addView(textView, hyg.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qrbVar.addView(frameLayout, hyg.s(-2, -1, q28.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: prb
            public final /* synthetic */ rrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                rrb rrbVar = this.b;
                switch (b3) {
                    case 0:
                        rrbVar.b(-1);
                        break;
                    case 1:
                        rrbVar.b(0);
                        break;
                    default:
                        rrbVar.b(1);
                        break;
                }
            }
        });
        y4h.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setTextColor(-1);
        textView2.setText(oo6.M0(2131744035, null));
        frameLayout2.addView(textView2, hyg.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qrbVar.addView(frameLayout2, hyg.s(-2, -1, q28.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: prb
            public final /* synthetic */ rrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                rrb rrbVar = this.b;
                switch (b3) {
                    case 0:
                        rrbVar.b(-1);
                        break;
                    case 1:
                        rrbVar.b(0);
                        break;
                    default:
                        rrbVar.b(1);
                        break;
                }
            }
        });
        y4h.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.o());
        textView3.setTextColor(-1);
        textView3.setText(oo6.M0(2131743900, null));
        frameLayout3.addView(textView3, hyg.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qrbVar.addView(frameLayout3, hyg.t(-2, -1, q28.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: prb
            public final /* synthetic */ rrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                rrb rrbVar = this.b;
                switch (b32) {
                    case 0:
                        rrbVar.b(-1);
                        break;
                    case 1:
                        rrbVar.b(0);
                        break;
                    default:
                        rrbVar.b(1);
                        break;
                }
            }
        });
        y4h.a(frameLayout3);
        addView(qrbVar, hyg.e(-2, -1, q28.x1));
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
        ofFloat.addUpdateListener(new zqb(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(c93.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            ege egeVar = this.x;
            if (egeVar != null) {
                egeVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((jtb) this).H.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, et4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // et4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(fr2.f(f, -1, -16777216));
        this.e.setTextColor(fr2.f(f, -1, -16777216));
        this.h.setTextColor(fr2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(ege egeVar) {
        this.x = egeVar;
    }

    public void setOnSwitchingModeListener(ege egeVar) {
        this.y = egeVar;
    }
}
